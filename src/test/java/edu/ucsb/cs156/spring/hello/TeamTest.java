package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.RequestEntity.BodyBuilder;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

   
    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)

    @Test
    public void equals_returns_correctly() {
        // Checking branch 1
        // team equals itself
        assertTrue(team.equals(team));



        // Checking branch 2
        // team does not equal a another object
        assertFalse(team.equals("test"));



        // Checking branch 3
        // team equals another team with the same name but same members
        Team testTeamTwo = new Team("test-team");
        assertTrue(team.equals(testTeamTwo));

        // team does not equal another team with a different name but same members
        Team testTeamThree = new Team("different-team");
        assertFalse(team.equals(testTeamThree));

        // team equals another team with same name and same members
        Team testTeamFour = new Team("test-team");
        testTeamFour.addMember("Alice");
        team.addMember("Alice");
        assertTrue(team.equals(testTeamFour));

        // team does not equal another team with same name but different members
        Team testTeamFive = new Team("test-team");
        testTeamFive.addMember("Bob");
        assertFalse(team.equals(testTeamFive));

        // team does not equal null
        assertFalse(team.equals(null));
    }

    @Test
    public void toString_returns_correct_string() {
        String expected = "Team(name=test-team, members=[])";
        assertEquals(expected, team.toString());
        team.addMember("Alice");
        expected = "Team(name=test-team, members=[Alice])";
        assertEquals(expected, team.toString());
    }

    @Test
    public void hashCode_returns_correct_hashcode() {
        Team sameNameTeam = new Team("test-team");
        // Testing 8 cases for differences in hashCodes

        // 1. Same name no members
        assertEquals(team.hashCode(), sameNameTeam.hashCode());

        // 2. Same name same members
        team.addMember("Alice");
        team.addMember("Bob");
        team.addMember("Candice");
        sameNameTeam.addMember("Alice");
        sameNameTeam.addMember("Bob");
        sameNameTeam.addMember("Candice");

        assertEquals(team.hashCode(), sameNameTeam.hashCode());

        // 3. Same name diffrent members w/ different count
        team.addMember("Diego");
        assertNotEquals(team.hashCode(), sameNameTeam.hashCode());

        // 4. Same name different members w/ same count
        sameNameTeam.addMember("Dracula");
        assertNotEquals(team.hashCode(), sameNameTeam.hashCode());


        // 5. Different name no members
        Team testTeamA = new Team();
        Team testTeamB = new Team("asdf");

        assertNotEquals(testTeamA.hashCode(), testTeamB.hashCode());

        // 6. Different name same members
        testTeamA.addMember("apoiejasidf");
        testTeamA.addMember("poijpoijpioj");
        testTeamA.addMember("jhv,bvmbn");

        testTeamB.addMember("apoiejasidf");
        testTeamB.addMember("poijpoijpioj");
        testTeamB.addMember("jhv,bvmbn");

        assertNotEquals(testTeamA.hashCode(), testTeamB.hashCode());

        // 7. Different name different members w/ different count

        testTeamA.addMember("null");
        assertNotEquals(testTeamA.hashCode(), testTeamB.hashCode());

        // 8. Different name different members w/ same count
        testTeamB.addMember("void");
        assertNotEquals(testTeamA.hashCode(), testTeamB.hashCode());



    }

    // @Test
    // public void test_setters_and_getters() {
    //     Team t = new Team();
    //     t.setName("new-team");
    //     assertEquals("new-team", t.getName());      
    //     t.addMember("Charlie");
    //     assertEquals(1, t.getMembers().size());
    //     assertEquals("Charlie", t.getMembers().get(0));
    //     ArrayList<String> newMembers = new ArrayList<String>();
    //     newMembers.add("David");
    //     newMembers.add("Eve");
    //     t.setMembers(newMembers);
    //     assertEquals(2, t.getMembers().size());
    //     assertEquals("David", t.getMembers().get(0));
    //     assertEquals("Eve", t.getMembers().get(1));
    //     t.removeMember("David");
    //     assertEquals(1, t.getMembers().size());
    //     assertEquals("Eve", t.getMembers().get(0));
    // }

}
