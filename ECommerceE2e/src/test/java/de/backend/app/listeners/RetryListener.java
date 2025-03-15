package de.backend.app.listeners;

import org.testng.IAnnotationTransformer;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;
import org.testng.annotations.ITestAnnotation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Iterator;

public class RetryListener implements IAnnotationTransformer, ITestListener {

    @Override
    public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
        annotation.setRetryAnalyzer(RetryAnalyzer.class);
    }

    @Override
    public void onFinish(ITestContext context) {
        // Remove skipped tests explicitly caused by successful retries
        Iterator<ITestResult> iterator = context.getSkippedTests().getAllResults().iterator();

        while (iterator.hasNext()) {
            ITestResult skippedTest = iterator.next();
            if (context.getPassedTests().getResults(skippedTest.getMethod()).size() > 0) {
                iterator.remove();
            }
        }
    }

    // Other listener methods clearly left empty
    @Override
    public void onTestStart(ITestResult result) {}

    @Override
    public void onTestSuccess(ITestResult result) {}

    @Override
    public void onTestFailure(ITestResult result) {}

    @Override
    public void onTestSkipped(ITestResult result) {}

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}

    @Override
    public void onStart(ITestContext context) {}
}
