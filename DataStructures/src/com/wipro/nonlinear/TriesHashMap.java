package com.wipro.nonlinear;

import java.util.ArrayList;
import java.util.List;

import java.util.HashMap;
import java.util.Map;

public class TriesHashMap {
	private final TrieNode root;
	
	class TrieNode{
		Map<Character, TrieNode> children;
		boolean endOfWord;
		public TrieNode() {
			children = new HashMap<>();
			endOfWord = false;
		}		
	}
	
	public TriesHashMap() {
		root = new TrieNode();
	}
	public void insert(String word) {
		TrieNode current = root;
		for(int i=0; i<word.length();i++) {
			char ch = word.charAt(i);
			TrieNode node = current.children.get(ch);
			if(node == null) {
				node = new TrieNode();
				current.children.put(ch, node);
			}
			current = node;
		}
		current.endOfWord =true;
		collectWords(root,new StringBuilder());
	}    
	
	public boolean search(String word) {
		
		TrieNode current=root;
		for(int i=0; i<word.length();i++) {
			char ch = word.charAt(i);
			TrieNode node=current.children.get(ch);
			
			if(node==null) {
				return false;
			}
			
			current=node;
			
		}
		return current.endOfWord;
	}

	private void collectWords(TrieNode current,StringBuilder prefix) {
		if(current.endOfWord) {
			System.out.println(prefix.toString());
		}
		for(Map.Entry<Character,TrieNode> entry:current.children.entrySet()) {
			prefix.append(entry.getKey());
			collectWords(entry.getValue(),prefix);
			prefix.deleteCharAt(prefix.length()-1);
		}
		
	}
	
	
	public static void main(String[] args) {
		TriesHashMap trie = new TriesHashMap();
		trie.insert("home");
		trie.insert("hot");
		trie.insert("hope");
		
		System.out.println(trie.root);
		System.out.println(trie.search("jkl"));

	}

}