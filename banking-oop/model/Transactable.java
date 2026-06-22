package model;

/**
 * ABSTRACTION PILLAR — Interface (pure contract)
 * Any class implementing this guarantees transfer capability.
 * Demonstrates interface-based abstraction and loose coupling.
 */
public interface Transactable {
    boolean transferTo(Account target, double amount);
}
