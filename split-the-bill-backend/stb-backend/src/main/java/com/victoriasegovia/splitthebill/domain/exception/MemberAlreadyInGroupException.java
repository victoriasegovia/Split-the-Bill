package com.victoriasegovia.splitthebill.domain.exception;

public class MemberAlreadyInGroupException extends RuntimeException {

    public MemberAlreadyInGroupException(String memberName, String groupName) {
        super("Member " + memberName + " already belongs to group " + groupName + ".");
    }
}
