package com.model;

import javax.ejb.Remote;

@Remote
public interface RemoteUser {
    void register(String name, String gender, String mobile, String email, String password);
}
