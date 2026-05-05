package com.narxoz.rpg.memento;

import com.narxoz.rpg.combatant.HeroMemento;
import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Caretaker — stores and returns HeroMementos without ever inspecting their contents.
 *
 * HeroMemento's getters are package-private to combatant, so the compiler
 * prevents this class from reading saved state. The mementos are fully opaque here.
 */
public class Caretaker {

    private final Deque<HeroMemento> history = new ArrayDeque<>();

    /** Pushes a new snapshot onto the stack. */
    public void save(HeroMemento memento) {
        history.push(memento);
    }

    /**
     * Removes and returns the most recent snapshot.
     * @throws java.util.NoSuchElementException if no snapshots are stored
     */
    public HeroMemento undo() {
        return history.pop();
    }

    /** Returns the most recent snapshot without removing it. */
    public HeroMemento peek() {
        return history.peek();
    }

    /** Returns how many snapshots are stored. */
    public int size() {
        return history.size();
    }
}
