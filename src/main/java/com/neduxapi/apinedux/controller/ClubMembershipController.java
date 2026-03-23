package com.neduxapi.apinedux.controller;

import com.neduxapi.apinedux.dto.MemberDTO;
import com.neduxapi.apinedux.entities.Compose;
import com.neduxapi.apinedux.services.ClubMembershipService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/clubs")
@CrossOrigin("*")
@Tag(name = "Club Memberships", description = "Gestion des membres et adhésions")
public class ClubMembershipController {

    @Autowired
    private ClubMembershipService membershipService;

    @PostMapping("/{idClub}/join")
    public ResponseEntity<Map<String, String>> join(@PathVariable Integer idClub, @RequestParam Integer idUser) {
        String message = membershipService.joinClub(idClub, idUser);
        return ResponseEntity.ok(Map.of("message", message));
    }

    @Operation(summary = "Voir les demandes d'adhésion en attente")
    @GetMapping("/{idClub}/join-requests")
    public ResponseEntity<List<MemberDTO>> getRequests(@PathVariable Integer idClub) {
        return ResponseEntity.ok(membershipService.getPendingRequests(idClub));
    }

    @Operation(summary = "Voir la liste des membres validés du club")
    @GetMapping("/{idClub}/members")
    public ResponseEntity<List<MemberDTO>> getMembers(@PathVariable Integer idClub) {
        return ResponseEntity.ok(membershipService.getValidatedMembers(idClub));
    }

    @PutMapping("/{idClub}/join-requests/{idUser}")
    public ResponseEntity<Void> handleRequest(
            @PathVariable Integer idClub,
            @PathVariable Integer idUser,
            @RequestBody Map<String, String> payload) {
        membershipService.updateJoinRequest(idClub, idUser, payload.get("status"));
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{idClub}/members/{idUser}/role")
    public ResponseEntity<Void> updateRole(
            @PathVariable Integer idClub,
            @PathVariable Integer idUser,
            @RequestBody Map<String, String> payload) {
        membershipService.updateRole(idClub, idUser, payload.get("newRole"));
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{idClub}/members/{idUser}")
    public ResponseEntity<Void> removeMember(@PathVariable Integer idClub, @PathVariable Integer idUser) {
        membershipService.leaveOrExclude(idClub, idUser);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{idClub}/roles")
    public ResponseEntity<List<String>> getRoles(@PathVariable Integer idClub) {
        return ResponseEntity.ok(membershipService.getUniqueRoles(idClub));
    }
}