package com.victoriasegovia.splitthebill.domain.exception;

public class MemberNotFoundInGroupException extends RuntimeException {

    public MemberNotFoundInGroupException(Long groupId) {
        super("Member not found in group with id: " + groupId);
    }
}
