package SenarioBasedProblems;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)  // Available at runtime for reflection
@Target({ElementType.TYPE, ElementType.METHOD}) 
public @interface APIDescription {
	String description();
}
