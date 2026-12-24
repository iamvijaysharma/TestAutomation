package main;

import com.intuit.karate.junit5.Karate;

public class RunnerClass {
    @Karate.Test
    Karate wheatherAPI(){
        return Karate.run("src/main/resources/post.feature")
                .outputCucumberJson(true);
    }
}
