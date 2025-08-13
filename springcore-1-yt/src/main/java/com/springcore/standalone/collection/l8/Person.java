package com.springcore.standalone.collection.l8;

import java.util.List;
import java.util.Map;
import java.util.Properties;

public class Person {
	
	private List<String> friends;
	private Map<String,Integer> feestru;
	private Properties properties;

	public List<String> getFriends() {
		return friends;
	}

	public void setFriends(List<String> friends) {
		this.friends = friends;
	}


	public Map<String, Integer> getFeestru() {
		return feestru;
	}

	public void setFeestru(Map<String, Integer> feestru) {
		this.feestru = feestru;
	}
	
	

	public Properties getProperties() {
		return properties;
	}

	public void setProperties(Properties properties) {
		this.properties = properties;
	}

	@Override
	public String toString() {
		return "Person [friends=" + friends + ", feestru=" + feestru + ", properties=" + properties + "]";
	}

	
	
	

}
