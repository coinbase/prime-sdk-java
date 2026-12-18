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
 * Whether a travel rule party is a person or a legal entity. - TRAVEL_RULE_PARTY_TYPE_UNSPECIFIED:
 * Not provided. The party is treated as a person. - TRAVEL_RULE_PARTY_TYPE_NATURAL_PERSON: A
 * person. - TRAVEL_RULE_PARTY_TYPE_LEGAL_PERSON: A legal entity, such as a company.
 */
public enum TravelRulePartyType {
  /** A person. */
  TRAVEL_RULE_PARTY_TYPE_NATURAL_PERSON,
  /** A legal entity, such as a company. */
  TRAVEL_RULE_PARTY_TYPE_LEGAL_PERSON
}
