package com.museu.museutrezemaio.model;

import java.util.Objects;

public abstract class EntidadeBase {
    private Integer id;

    public EntidadeBase() {}

    public EntidadeBase(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        EntidadeBase other = (EntidadeBase) obj;
        return Objects.equals(id, other.id);
    }
}
