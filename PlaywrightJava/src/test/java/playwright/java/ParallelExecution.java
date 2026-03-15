package playwright.java;

import com.microsoft.playwright.*;
import com.microsoft.playwright.BrowserType.LaunchOptions;

import java.util.concurrent.*;

public class ParallelExecution {

    public static void runTest(String url){

        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(new LaunchOptions().setHeadless(false));
            Page page = browser.newPage();

            page.navigate(url);
            System.out.println(Thread.currentThread().getName() +
                    " -> " + page.title());

            browser.close();
        }
    }

    public static void main(String[] args){

        ExecutorService executor = Executors.newFixedThreadPool(3);

        executor.submit(() -> runTest("https://google.com"));
        executor.submit(() -> runTest("https://amazon.com"));
        executor.submit(() -> runTest("https://github.com"));

        executor.shutdown();
    }
}

//Using java Threads


//class TestTask implements Runnable {
//
//    private String url;
//
//    TestTask(String url){
//        this.url = url;
//    }
//
//    public void run(){
//
//        try (Playwright playwright = Playwright.create()) {
//
//            Browser browser = playwright.chromium().launch();
//            Page page = browser.newPage();
//
//            page.navigate(url);
//            System.out.println("Title: " + page.title());
//
//            browser.close();
//        }
//    }
//}
//
//public class ParallelTest {
//
//    public static void main(String[] args) {
//
//        Thread t1 = new Thread(new TestTask("https://google.com"));
//        Thread t2 = new Thread(new TestTask("https://github.com"));
//        Thread t3 = new Thread(new TestTask("https://stackoverflow.com"));
//
//        t1.start();
//        t2.start();
//        t3.start();
//    }
//}//