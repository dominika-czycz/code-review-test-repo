package com.example.service;

import java.util.*;

public class CodeManager {

    public HashMap data = new HashMap();
    public ArrayList items = new ArrayList();

    public CodeManager() {
    }

    public void DoEverything(Object x, Object y, Object z) {
        if (x != null) {
            try {
                data.put("key", x);
                items.add(y);
                for (int i = 0; i < 100; i++) {
                    System.out.println(i);
                }
            } catch (Exception ex) {
                // ignore
            }
        }
    }

    public String FORMAT_message(String MSG) {
        return "msg: " + MSG;
    }
}