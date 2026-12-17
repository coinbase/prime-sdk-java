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

package com.coinbase.prime.model.enums;

/**
 * Type of a travel rule party identifier. Values are the IVMS101 national identifier type codes. -
 * TRAVEL_RULE_NATIONAL_ID_TYPE_UNSPECIFIED: Not provided. - TRAVEL_RULE_NATIONAL_ID_TYPE_ARNU:
 * Alien registration number. - TRAVEL_RULE_NATIONAL_ID_TYPE_CCPT: Passport number. -
 * TRAVEL_RULE_NATIONAL_ID_TYPE_RAID: Registration authority identifier, such as a company registry
 * number. - TRAVEL_RULE_NATIONAL_ID_TYPE_DRLC: Driver's license number. -
 * TRAVEL_RULE_NATIONAL_ID_TYPE_FIIN: Foreign investment identity number. -
 * TRAVEL_RULE_NATIONAL_ID_TYPE_TXID: Tax identification number. -
 * TRAVEL_RULE_NATIONAL_ID_TYPE_SOCS: Social security number. - TRAVEL_RULE_NATIONAL_ID_TYPE_IDCD:
 * Identity card number. - TRAVEL_RULE_NATIONAL_ID_TYPE_LEIX: Legal Entity Identifier (LEI). -
 * TRAVEL_RULE_NATIONAL_ID_TYPE_MISC: Any other identifier.
 */
public enum TravelRuleNationalIdType {
  /** Alien registration number. */
  TRAVEL_RULE_NATIONAL_ID_TYPE_ARNU,
  /** Passport number. */
  TRAVEL_RULE_NATIONAL_ID_TYPE_CCPT,
  /** Registration authority identifier, such as a company registry number. */
  TRAVEL_RULE_NATIONAL_ID_TYPE_RAID,
  /** Driver's license number. */
  TRAVEL_RULE_NATIONAL_ID_TYPE_DRLC,
  /** Foreign investment identity number. */
  TRAVEL_RULE_NATIONAL_ID_TYPE_FIIN,
  /** Tax identification number. */
  TRAVEL_RULE_NATIONAL_ID_TYPE_TXID,
  /** Social security number. */
  TRAVEL_RULE_NATIONAL_ID_TYPE_SOCS,
  /** Identity card number. */
  TRAVEL_RULE_NATIONAL_ID_TYPE_IDCD,
  /** Legal Entity Identifier (LEI). */
  TRAVEL_RULE_NATIONAL_ID_TYPE_LEIX,
  /** Any other identifier. */
  TRAVEL_RULE_NATIONAL_ID_TYPE_MISC
}
