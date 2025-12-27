package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final List<Map<String, Object>> members = new ArrayList<>();

    @PostMapping
    public ResponseEntity<Map<String, Object>> addMember(
            @RequestBody Map<String, Object> member) {

        member.put("memberId", members.size() + 1);
        members.add(member);
        return ResponseEntity.status(HttpStatus.CREATED).body(member);
    }

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllMembers() {
        return ResponseEntity.ok(members);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getMemberById(@PathVariable int id) {
        return ResponseEntity.ok(members.get(id - 1));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateMember(
            @PathVariable int id,
            @RequestBody Map<String, Object> member) {

        member.put("memberId", id);
        members.set(id - 1, member);
        return ResponseEntity.ok(member);
    }
    
@GetMapping("/email/{email}")
public ResponseEntity<List<Map<String, Object>>> getMembersByEmail(
        @PathVariable String email) {

    List<Map<String, Object>> result = new ArrayList<>();

    for (Map<String, Object> member : members) {
        if (email.equals(member.get("email"))) {
            result.add(member);
        }
    }

    return ResponseEntity.ok(result);
}   


@GetMapping("/phone/{phone}")
public ResponseEntity<?> getMembersByPhone(@PathVariable String phone) {

    List<Map<String, Object>> result = new ArrayList<>();

    for (Map<String, Object> member : members) {
        if (phone.equals(member.get("phone"))) {
            result.add(member);
        }
    }

    if (result.isEmpty()) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body("No member found with phone: " + phone);
    }

    return ResponseEntity.ok(result);
}



}
