package com.victoriasegovia.splitthebill.infrastructure.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.domain.port.outbound.GroupPortOutbound;

@Component
public class DataSeeder implements CommandLineRunner {

    private static final String MARTA = "Marta";
    private static final String UMBERTO = "Umberto";
    private static final String ANTONIO = "Antonio";

    private final GroupPortOutbound groupRepository;

    public DataSeeder(GroupPortOutbound groupRepository) {
        this.groupRepository = groupRepository;
    }

    @Override
    public void run(String... args) {
        groupRepository.save(newGroup("Viaje a las Islas Canarias"));

        Group cena = groupRepository.save(newGroup("Cena de navidad"));
        cena = groupRepository.save(cena.addMember(newMember(MARTA)));
        groupRepository.save(cena.addExpense(newExpense("Café en la plaza mayor", member(cena, MARTA), 2.50)));

        Group cumple = groupRepository.save(newGroup("Cumpleaños de Marta"));
        cumple = groupRepository.save(cumple
                .addMember(newMember(MARTA))
                .addMember(newMember(UMBERTO))
                .addMember(newMember(ANTONIO)));
        cumple = groupRepository.save(cumple.addExpense(newExpense("Socarrat", member(cumple, MARTA), 33.50)));
        groupRepository.save(cumple.addExpense(newExpense("Surfing the turists", member(cumple, UMBERTO), 50.50)));
    }

    private Group newGroup(String name) {
        return new Group(null, name, List.of(), List.of());
    }

    private GroupMember newMember(String name) {
        return new GroupMember(null, name);
    }

    private GroupExpense newExpense(String title, GroupMember payer, double totalAmount) {
        return new GroupExpense(null, title, payer, totalAmount);
    }

    private GroupMember member(Group group, String name) {
        return group.members().stream()
                .filter(member -> member.hasName(name))
                .findFirst()
                .orElseThrow();
    }
}
