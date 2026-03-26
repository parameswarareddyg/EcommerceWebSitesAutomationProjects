package com.gunnampalli.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.gunnampalli.enums.CategoryType;
/**
 * This FrameworkAnnotation is a Dynamic Annotation type it is not in built from java or selenium
 * This annotation helps us to link authors and categories to add in ExtentReport.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface FrameworkAnnotation {
	public String[] authors();
	public CategoryType[] categories();
}
