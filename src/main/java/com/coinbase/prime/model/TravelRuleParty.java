/*
 * Copyright 2025-present Coinbase Global, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *  http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 *  Do not edit the class manually.
 */

package com.coinbase.prime.model;

import com.coinbase.prime.model.enums.TravelRulePartyType;
import com.coinbase.prime.model.enums.TravelRuleWalletType;
import com.fasterxml.jackson.annotation.JsonProperty;

/** Represents a party in a travel rule transfer (originator or beneficiary). */
public class TravelRuleParty {
  /** Legal name (for entities or simple name format) */
  private String name;

  /** Natural person name components */
  @JsonProperty("natural_person_name")
  private NaturalPersonName naturalPersonName;

  /** Detailed address information */
  private DetailedAddress address;

  /**
   * - TRAVEL_RULE_WALLET_TYPE_UNSPECIFIED: Default unspecified wallet type -
   * TRAVEL_RULE_WALLET_TYPE_VASP: Centralized exchange wallet -
   * TRAVEL_RULE_WALLET_TYPE_SELF_CUSTODIED: Self-hosted/custodial wallet
   */
  @JsonProperty("wallet_type")
  private TravelRuleWalletType walletType;

  /** VASP identifier when wallet_type is VASP */
  @JsonProperty("vasp_id")
  private String vaspId;

  /** VASP name fallback when vasp_id is unknown */
  @JsonProperty("vasp_name")
  private String vaspName;

  /**
   * Personal identifier for travel rule compliance. This field is deprecated and will be removed in
   * the future. Use national_id. For individuals: passport number, national ID, driver's license.
   * For institutions: LEI (Legal Entity Identifier). If both personal_id and national_id are sent,
   * national_id is used.
   */
  @JsonProperty("personal_id")
  private String personalId;

  /**
   * * A full date, with non-zero year, month, and day values. * A month and day, with a zero year
   * (for example, an anniversary). * A year on its own, with a zero month and a zero day. * A year
   * and month, with a zero day (for example, a credit card expiration date). Related types: *
   * [google.type.TimeOfDay][google.type.TimeOfDay] * [google.type.DateTime][google.type.DateTime] *
   * [google.protobuf.Timestamp][google.protobuf.Timestamp]
   */
  @JsonProperty("date_of_birth")
  private DateOfBirth dateOfBirth;

  /** Telephone number for contact purposes. */
  @JsonProperty("telephone_number")
  private String telephoneNumber;

  /** Account identifier for travel rule compliance. If not provided, defaults to portfolio ID. */
  @JsonProperty("account_id")
  private String accountId;

  /** Detailed address information */
  @JsonProperty("vasp_address")
  private DetailedAddress vaspAddress;

  /**
   * Whether a travel rule party is a person or a legal entity. -
   * TRAVEL_RULE_PARTY_TYPE_UNSPECIFIED: Not provided. The party is treated as a person. -
   * TRAVEL_RULE_PARTY_TYPE_NATURAL_PERSON: A person. - TRAVEL_RULE_PARTY_TYPE_LEGAL_PERSON: A legal
   * entity, such as a company.
   */
  @JsonProperty("party_type")
  private TravelRulePartyType partyType;

  /** Structured identifier of a travel rule party, following IVMS101. */
  @JsonProperty("national_id")
  private TravelRuleNationalId nationalId;

  public TravelRuleParty() {}

  public TravelRuleParty(Builder builder) {
    this.name = builder.name;
    this.naturalPersonName = builder.naturalPersonName;
    this.address = builder.address;
    this.walletType = builder.walletType;
    this.vaspId = builder.vaspId;
    this.vaspName = builder.vaspName;
    this.personalId = builder.personalId;
    this.dateOfBirth = builder.dateOfBirth;
    this.telephoneNumber = builder.telephoneNumber;
    this.accountId = builder.accountId;
    this.vaspAddress = builder.vaspAddress;
    this.partyType = builder.partyType;
    this.nationalId = builder.nationalId;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public NaturalPersonName getNaturalPersonName() {
    return naturalPersonName;
  }

  public void setNaturalPersonName(NaturalPersonName naturalPersonName) {
    this.naturalPersonName = naturalPersonName;
  }

  public DetailedAddress getAddress() {
    return address;
  }

  public void setAddress(DetailedAddress address) {
    this.address = address;
  }

  public TravelRuleWalletType getWalletType() {
    return walletType;
  }

  public void setWalletType(TravelRuleWalletType walletType) {
    this.walletType = walletType;
  }

  public String getVaspId() {
    return vaspId;
  }

  public void setVaspId(String vaspId) {
    this.vaspId = vaspId;
  }

  public String getVaspName() {
    return vaspName;
  }

  public void setVaspName(String vaspName) {
    this.vaspName = vaspName;
  }

  public String getPersonalId() {
    return personalId;
  }

  public void setPersonalId(String personalId) {
    this.personalId = personalId;
  }

  public DateOfBirth getDateOfBirth() {
    return dateOfBirth;
  }

  public void setDateOfBirth(DateOfBirth dateOfBirth) {
    this.dateOfBirth = dateOfBirth;
  }

  public String getTelephoneNumber() {
    return telephoneNumber;
  }

  public void setTelephoneNumber(String telephoneNumber) {
    this.telephoneNumber = telephoneNumber;
  }

  public String getAccountId() {
    return accountId;
  }

  public void setAccountId(String accountId) {
    this.accountId = accountId;
  }

  public DetailedAddress getVaspAddress() {
    return vaspAddress;
  }

  public void setVaspAddress(DetailedAddress vaspAddress) {
    this.vaspAddress = vaspAddress;
  }

  public TravelRulePartyType getPartyType() {
    return partyType;
  }

  public void setPartyType(TravelRulePartyType partyType) {
    this.partyType = partyType;
  }

  public TravelRuleNationalId getNationalId() {
    return nationalId;
  }

  public void setNationalId(TravelRuleNationalId nationalId) {
    this.nationalId = nationalId;
  }

  public static class Builder {
    private String name;

    private NaturalPersonName naturalPersonName;

    private DetailedAddress address;

    private TravelRuleWalletType walletType;

    private String vaspId;

    private String vaspName;

    private String personalId;

    private DateOfBirth dateOfBirth;

    private String telephoneNumber;

    private String accountId;

    private DetailedAddress vaspAddress;

    private TravelRulePartyType partyType;

    private TravelRuleNationalId nationalId;

    public Builder name(String name) {
      this.name = name;
      return this;
    }

    public Builder naturalPersonName(NaturalPersonName naturalPersonName) {
      this.naturalPersonName = naturalPersonName;
      return this;
    }

    public Builder address(DetailedAddress address) {
      this.address = address;
      return this;
    }

    public Builder walletType(TravelRuleWalletType walletType) {
      this.walletType = walletType;
      return this;
    }

    public Builder vaspId(String vaspId) {
      this.vaspId = vaspId;
      return this;
    }

    public Builder vaspName(String vaspName) {
      this.vaspName = vaspName;
      return this;
    }

    public Builder personalId(String personalId) {
      this.personalId = personalId;
      return this;
    }

    public Builder dateOfBirth(DateOfBirth dateOfBirth) {
      this.dateOfBirth = dateOfBirth;
      return this;
    }

    public Builder telephoneNumber(String telephoneNumber) {
      this.telephoneNumber = telephoneNumber;
      return this;
    }

    public Builder accountId(String accountId) {
      this.accountId = accountId;
      return this;
    }

    public Builder vaspAddress(DetailedAddress vaspAddress) {
      this.vaspAddress = vaspAddress;
      return this;
    }

    public Builder partyType(TravelRulePartyType partyType) {
      this.partyType = partyType;
      return this;
    }

    public Builder nationalId(TravelRuleNationalId nationalId) {
      this.nationalId = nationalId;
      return this;
    }

    public TravelRuleParty build() {
      return new TravelRuleParty(this);
    }
  }
}
