package org.example.myproject.logic;

import org.example.myproject.model.Region;

public interface Rule {
    /**
     * @return true, if region fits the rule
     */
    boolean check(Region region);
}