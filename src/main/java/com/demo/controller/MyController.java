package com.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

	// localhost:9100/
	@GetMapping(value = "/")
	public void m1() {
		System.out.println("m1 method calld...");
	}

	// localhost:9100/1
	@GetMapping(value = "1")
	public void m2() {
		System.out.println("m2 method called...");
	}

	// localhost:9100/2
	// localhost:9100/3
	// localhost:9100/4
	@GetMapping(value = { "2", "3", "4" })
	public void m3() {
		System.out.println("m3 method called...");
	}

	// localhost:9100/5?s1=INDIA
	@GetMapping(value = "5")
	public String m4(String s1) {
		return s1;
	}

	// localhost:9100/6?a=INDIA
	@GetMapping(value = "6")
	public String m5(@RequestParam("a") String s1) {
		return s1;
	}

	// localhost:9100/INDIA or localhost:9100/7/INDIA
	@GetMapping(value = "{s1}") // @GetMapping(value="7/{s1}")
	public String m6(@PathVariable String s1) {
		return s1;
	}

	// localhost:9100/8/10/20
	@GetMapping(value = "8/{a}/{b}")
	public int m7(@PathVariable int a, @PathVariable int b) {
		return a + b;
	}

	// localhost:9100/9/10/INDIA
	@GetMapping(value = "9/{a}/{s1}")
	public String m8(@PathVariable int a, @PathVariable String s1) {
		return a+s1;
	}
}
