package com.foodnfun.favrioutes.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;



@Document
public class Items {
	
@Id
String id;   // item Id
String image;
String title;
String calories;
String carbs;

public String getId() {
	return id;
}
public void setId(String id) {
	this.id = id;
}
public String getImage() {
	return image;
}
public void setImage(String image) {
	this.image = image;
}
public String getTitle() {
	return title;
}
public void setTitle(String title) {
	this.title = title;
}
public String getCalories() {
	return calories;
}
public void setCalories(String calories) {
	this.calories = calories;
}
public String getCarbs() {
	return carbs;
}
public void setCarbs(String carbs) {
	this.carbs = carbs;
}

}
