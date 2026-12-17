/*
 * Copyright 2026-present Coinbase Global, Inc.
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

import com.coinbase.prime.model.enums.TravelRuleNationalIdType;
import com.fasterxml.jackson.annotation.JsonProperty;

/** Structured identifier of a travel rule party, following IVMS101. */
public class TravelRuleNationalId {
  /**
   * Type of a travel rule party identifier. Values are the IVMS101 national identifier type codes.
   * - TRAVEL_RULE_NATIONAL_ID_TYPE_UNSPECIFIED: Not provided. - TRAVEL_RULE_NATIONAL_ID_TYPE_ARNU:
   * Alien registration number. - TRAVEL_RULE_NATIONAL_ID_TYPE_CCPT: Passport number. -
   * TRAVEL_RULE_NATIONAL_ID_TYPE_RAID: Registration authority identifier, such as a company
   * registry number. - TRAVEL_RULE_NATIONAL_ID_TYPE_DRLC: Driver's license number. -
   * TRAVEL_RULE_NATIONAL_ID_TYPE_FIIN: Foreign investment identity number. -
   * TRAVEL_RULE_NATIONAL_ID_TYPE_TXID: Tax identification number. -
   * TRAVEL_RULE_NATIONAL_ID_TYPE_SOCS: Social security number. - TRAVEL_RULE_NATIONAL_ID_TYPE_IDCD:
   * Identity card number. - TRAVEL_RULE_NATIONAL_ID_TYPE_LEIX: Legal Entity Identifier (LEI). -
   * TRAVEL_RULE_NATIONAL_ID_TYPE_MISC: Any other identifier.
   */
  private TravelRuleNationalIdType type;

  /** The identifier. Must not contain \":\". */
  private String id;

  /** ISO 3166-1 alpha-2 country that issued the identifier. People only. */
  @JsonProperty("issuing_country")
  private String issuingCountry;

  /**
   * GLEIF registration authority code, for example RA000585. Legal entities only. Required unless
   * the type is TRAVEL_RULE_NATIONAL_ID_TYPE_LEIX.
   */
  @JsonProperty("registration_authority")
  private String registrationAuthority;

  public TravelRuleNationalId() {}

  public TravelRuleNationalId(Builder builder) {
    this.type = builder.type;
    this.id = builder.id;
    this.issuingCountry = builder.issuingCountry;
    this.registrationAuthority = builder.registrationAuthority;
  }

  public TravelRuleNationalIdType getType() {
    return type;
  }

  public void setType(TravelRuleNationalIdType type) {
    this.type = type;
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public String getIssuingCountry() {
    return issuingCountry;
  }

  public void setIssuingCountry(String issuingCountry) {
    this.issuingCountry = issuingCountry;
  }

  public String getRegistrationAuthority() {
    return registrationAuthority;
  }

  public void setRegistrationAuthority(String registrationAuthority) {
    this.registrationAuthority = registrationAuthority;
  }

  public static class Builder {
    private TravelRuleNationalIdType type;

    private String id;

    private String issuingCountry;

    private String registrationAuthority;

    public Builder type(TravelRuleNationalIdType type) {
      this.type = type;
      return this;
    }

    public Builder id(String id) {
      this.id = id;
      return this;
    }

    public Builder issuingCountry(String issuingCountry) {
      this.issuingCountry = issuingCountry;
      return this;
    }

    public Builder registrationAuthority(String registrationAuthority) {
      this.registrationAuthority = registrationAuthority;
      return this;
    }

    public TravelRuleNationalId build() {
      return new TravelRuleNationalId(this);
    }
  }
}
