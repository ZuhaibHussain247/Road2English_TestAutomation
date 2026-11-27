package road2english;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.*;
class Page {
 final WebDriver d; final WebDriverWait wait;
 Page(WebDriver d){this.d=d; wait=new WebDriverWait(d,Duration.ofSeconds(12));}
 By css(String s){return By.cssSelector(s);}
 WebElement el(String s){return wait.until(ExpectedConditions.visibilityOfElementLocated(css(s)));}
 void click(String s){wait.until(ExpectedConditions.elementToBeClickable(css(s))).click();}
 String text(String s){return el(s).getText();}
 String attr(String s,String a){return el(s).getDomAttribute(a);}
 int count(String s){return d.findElements(css(s)).size();}
 boolean enabled(String s){return el(s).isEnabled();}
}
class Home extends Page {
 Home(WebDriver d){super(d);}
 void open(){d.get(System.getProperty("baseUrl","https://zuhaibhussain247.github.io/Road2English/")); el("#start-test");}
 void mode(String m){click("[data-mode='"+m+"']");}
 void clear(){click("#toggle-all-topics");}
 void firstTopic(){click("[data-topic]:first-child");}
 String topic(){return attr("[data-topic]:first-child","data-topic");}
 void size(int n){new Select(el("#practice-count")).selectByValue(String.valueOf(n));}
 void start(){click("#start-test");}
}
class Quiz extends Page {
 Quiz(WebDriver d){super(d);}
 int total(){return Integer.parseInt(attr("[role=progressbar]","aria-valuemax"));}
 int current(){return Integer.parseInt(attr("[role=progressbar]","aria-valuenow"));}
 int required(){return attr(".answer-list","role").equals("group")?2:1;}
 void choose(int i){click("[data-answer='"+i+"']");}
 void jump(int i){click("[data-question='"+i+"']");}
 void answerFirst(){for(int i=0;i<required();i++)choose(i);}
 void seek(int required){for(int i=0;i<total();i++){jump(i);if(required()==required)return;}throw new AssertionError("No question with "+required+" answers in full pool");}
 // Read-only question-bank oracle, mapped by visible option text, not app scoring functions.
 @SuppressWarnings("unchecked") List<Integer> correct(){
 Object value=((JavascriptExecutor)d).executeScript("const q=window.questionBank.find(q=>q.question===arguments[0]); if(!q)return null; return (Array.isArray(q.answer)?q.answer:[q.answer]).map(i=>q.options[i]);",text(".question-title"));
 if(!(value instanceof List<?>))throw new AssertionError("Question missing from bank");
 List<?> expected=(List<?>)value; List<Integer> indices=new ArrayList<>();
 for(int i=0;i<count("[data-answer]");i++)if(expected.contains(text("[data-answer='"+i+"'] .option-text")))indices.add(i);
 if(indices.size()!=required())throw new AssertionError("Ambiguous answer oracle"); return indices;
 }
 void answer(boolean right){List<Integer> keys=correct(); if(!right){int wrong=0;while(keys.contains(wrong))wrong++;keys=new ArrayList<>(keys);keys.set(0,wrong);}for(int i:keys)choose(i);}
 int seconds(){String[] t=text("#timer span:last-child").split(":");return Integer.parseInt(t[0])*60+Integer.parseInt(t[1]);}
}
class Results extends Page {
 Results(WebDriver d){super(d);}
 void review(int i){click("[data-review='"+i+"']");}
}
