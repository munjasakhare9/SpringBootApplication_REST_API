package com.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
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
		return a + s1;
	}

	// localhost:9100/10?arr=10,20,30,40,50
	@GetMapping(value = "10")
	public int[] m9(int arr[]) {
		return arr;
	}

	// localhost:9100/11/10,20,30,40,50
	@GetMapping(value = "11/{arr}")
	public int[] m10(@PathVariable int[] arr) {
		return arr;
	}

	// localhost:9100/12
	@GetMapping(value = "12")
	public int[] m11(@RequestBody int arr[]) {
		return arr;
	}

	// localhost:9100/13
	@GetMapping(value = "/13")
	public List<Integer> m12(@RequestBody List<Integer> list) {
		return list;
	}

	// localhost:9100/14?list=10,20,30,40
	@GetMapping(value = "/14")
	public List<Integer> m13(@RequestParam List<Integer> list) {
		return list;
	}

	// localhost:9100/15
	@GetMapping(value = "/15")
	public Map<String, List> m14(@RequestBody Map<String, List> m) {
		return m;
	}

	// localhost:9100/16
	@GetMapping(value = "/16")
	public Student m16(@RequestBody Student s) {
		return s;
	}

	// localhost:9100/17?id=20&name=abc&city=mumbai&percentage=90.60
	@GetMapping(value = "/17")
	public Student m17(Student s) {
		return s;
	}

	// localhost:9100/18
	@GetMapping(value = "/18")
	public List<Student> m18(@RequestBody List<Student> list) {
		return list;
	}

	//localhost:9100/19/100/200?c=Bharat
	@GetMapping(value = "/19/{a}/{b}")
	public Map<String, Object> m19(@RequestBody Student s1, @PathVariable int a, @PathVariable int b, String c) {
		Map<String, Object> m = new HashMap<>();
		m.put("student", s1);
		m.put("a", a);
		m.put("b", b);
		m.put("c", c);

		return m;

	}

}
