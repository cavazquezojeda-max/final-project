package org.carlos;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddressTest {
    @Test
    void isPostalCodeValid_valid() {
        assertTrue(Address.isPostalCodeValid("A1B2C3"));
    }

    @Test
    void isPostalCodeValid_wrongFormat() {
        assertFalse(Address.isPostalCodeValid("1A2B3C"));
    }

    @Test
    void isPostalCodeValid_wrongLength() {
        assertFalse(Address.isPostalCodeValid("A1B2C"));
        assertFalse(Address.isPostalCodeValid("A1B 2C3"));
    }

    @Test
    void isPostalCodeValid_null() {
        assertFalse(Address.isPostalCodeValid(null));
    }

    @Test
    void constructor_validCodeIsUppercased() {
        Address address = new Address(1, "Main", "Montreal", Province.QC, "a1b2c3");
        assertEquals("A1B2C3", address.getPostalCode());
    }

    @Test
    void constructor_invalidCodeLeavesFieldsEmpty() {
        Address address = new Address(1, "Main", "Montreal", Province.QC, "bad");
        assertEquals(0, address.getStreetNo());
        assertNull(address.getStreet());
        assertNull(address.getProvince());
        assertNull(address.getPostalCode());
    }
}
