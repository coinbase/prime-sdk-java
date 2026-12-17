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

/** A best-effort decoded argument passed to a contract function */
public class DecodedFunctionArgument {
  /** The decoded parameter name */
  private String name;

  /** The Solidity ABI type of the parameter */
  private String type;

  /**
   * The decoded value as a string. Values of top-level bytes and fixed-size bytesN parameters, and
   * one-dimensional arrays of them, are hex-encoded with a 0x prefix.
   */
  private String value;

  public DecodedFunctionArgument() {}

  public DecodedFunctionArgument(Builder builder) {
    this.name = builder.name;
    this.type = builder.type;
    this.value = builder.value;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public String getValue() {
    return value;
  }

  public void setValue(String value) {
    this.value = value;
  }

  public static class Builder {
    private String name;

    private String type;

    private String value;

    public Builder name(String name) {
      this.name = name;
      return this;
    }

    public Builder type(String type) {
      this.type = type;
      return this;
    }

    public Builder value(String value) {
      this.value = value;
      return this;
    }

    public DecodedFunctionArgument build() {
      return new DecodedFunctionArgument(this);
    }
  }
}
