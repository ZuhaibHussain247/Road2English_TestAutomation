package road2english;
import io.cucumber.java.*;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import static org.junit.jupiter.api.Assertions.*;
public class Steps {
 WebDriver d; Home h; Quiz q; Results r; String topic; int initial;
 @Before public void setup(){ChromeOptions o=new ChromeOptions();if(Boolean.parseBoolean(System.getProperty("headless","true")))o.addArguments("--headless=new");o.addArguments("--window-size=1440,1000");d=new ChromeDriver(o);d.manage().timeouts().pageLoadTimeout(java.time.Duration.ofSeconds(30));h=new Home(d);q=new Quiz(d);r=new Results(d);}
 @After public void cleanup(Scenario s){if(d!=null){try{if(s.isFailed())s.attach(((TakesScreenshot)d).getScreenshotAs(OutputType.BYTES),"image/png","Failure");}finally{d.quit();}}}
 @Given("the homepage is open") public void home(){h.open();}
 @Then("the default setup is available") public void defaults(){assertTrue(d.getTitle().contains("Road2English"));assertEquals(5,h.count("[data-topic]"));assertEquals("100",h.text(".question-pool-count span"));assertEquals("true",h.attr("[data-mode=practice]","aria-pressed"));}
 @When("I clear all topics") public void clear(){h.clear();}
 @Then("starting is disabled") public void disabled(){assertFalse(h.enabled("#start-test"));assertEquals("0",h.text(".question-pool-count span"));}
 @When("I select only the first topic") public void topic(){topic=h.topic();h.firstTopic();}
 @When("I start practice with {int} questions") public void practice(int n){h.size(n);h.start();}
 @Then("the session contains {int} questions") public void length(int n){assertEquals(n,q.total());assertEquals(n,q.count("[data-question]"));}
 @Then("all questions belong to the selected topic") public void allTopic(){for(int i=0;i<q.total();i++){q.jump(i);assertEquals(topic,q.text(".topic-tag"));}}
 @Then("practice has no timer") public void noTimer(){assertEquals(0,q.count("#timer"));}
 @When("I submit the session") public void submit(){q.click("#submit-test");}
 @Then("submission is blocked at an unanswered question") public void blocked(){assertTrue(q.text("[role=alert]").contains("Complete every question"));assertEquals(1,q.current());}
 @When("I find a question requiring {int} answers") public void seek(int n){q.seek(n);}
 @When("I choose the first answer") public void first(){q.choose(0);}
 @Then("checking is disabled") public void checkDisabled(){assertFalse(q.enabled("#check-answer"));}
 @When("I choose the second answer") public void second(){q.choose(1);}
 @Then("the selection limit is enforced") public void limit(){assertEquals(2,q.count("[data-answer][aria-checked=true]"));assertFalse(q.enabled("[data-answer='2']"));assertTrue(q.enabled("#check-answer"));}
 @When("I answer correctly and check") public void correct(){q.answer(true);q.click("#check-answer");}
 @When("I answer incorrectly and check") public void incorrect(){q.answer(false);q.click("#check-answer");}
 @Then("feedback is {string} and answers are locked") public void feedback(String kind){assertEquals(1,q.count(".feedback-"+kind));assertFalse(q.text(".answer-feedback p").isBlank());assertEquals(q.count("[data-answer]"),q.count("[data-answer]:disabled"));}
 @When("I answer the first question and navigate away and back") public void navigate(){q.answerFirst();initial=q.count("[data-answer][aria-checked=true]");q.click("#next-question");assertEquals(2,q.current());q.click("#previous-question");}
 @Then("the first answer is retained") public void retained(){assertEquals(1,q.current());assertEquals(initial,q.count("[data-answer][aria-checked=true]"));assertEquals("true",q.attr("[data-answer='0']","aria-checked"));assertFalse(q.enabled("#previous-question"));}
 @When("I complete the session with {int} correct answers") public void complete(int n){for(int i=0;i<q.total();i++){q.jump(i);q.answer(i<n);}submit();}
 @Then("results show {int} out of {int} and {string}") public void score(int n,int total,String status){assertEquals(n+" / "+total,r.text(".score-card strong").replaceAll("\\s+"," "));assertEquals(Math.round(100.0*n/total)+"% · "+status,r.text(".score-percent"));assertEquals(total,r.count("[data-review]"));}
 @Then("I can review the last question and restart") public void review(){int n=r.count("[data-review]");r.review(n-1);assertTrue(r.text(".review-topline").contains("QUESTION "+n));assertFalse(r.text(".review-explanation p").isBlank());assertFalse(r.enabled("#review-next"));r.click("#new-test");h.el("#start-test");}
 @When("I start a full mock exam") public void exam(){h.mode("exam");h.start();}
 @Then("the exam timer counts down from 45 minutes") public void timer(){int start=q.seconds();assertTrue(start<=2700&&start>=2690,"Unexpected starting time: "+start);q.wait.until(x->q.seconds()<start);}
 @When("I exit the session") public void exit(){q.click("#exit-test");}
 @Then("the homepage is displayed") public void displayed(){assertTrue(h.el("#start-test").isDisplayed());assertEquals(0,h.count(".quiz-page"));}
 @Then("mock exam answers cannot be checked before submission") public void examPolicy(){q.answerFirst();assertTrue(q.count("#check-answer")==0||!q.enabled("#check-answer"),"Mock exam exposes answer checking");}
}
