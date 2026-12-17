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

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Venue-calculated margin of the portfolio for the order's settlement currency, now and with the
 * order. Projected values come from the venue's order simulation.
 */
public class VenueMarginPreview {
  /** The settlement currency all margin values in this object are in, e.g. BTC or USDC */
  @JsonProperty("settlement_currency")
  private String settlementCurrency;

  /**
   * Initial margin the venue requires for this order on its own, in `settlement_currency`. It
   * ignores the portfolio's existing positions, so it can differ from `projected_initial_margin`
   * minus `current_initial_margin`, which includes netting against them. Empty when unknown, which
   * is not zero.
   */
  @JsonProperty("order_margin")
  private String orderMargin;

  /**
   * Initial margin of the whole portfolio now, in `settlement_currency`. Empty when unknown, which
   * is not zero.
   */
  @JsonProperty("current_initial_margin")
  private String currentInitialMargin;

  /**
   * Initial margin of the whole portfolio with this order, as estimated by the venue's order
   * simulation, in `settlement_currency`. Empty when unknown, which is not zero.
   */
  @JsonProperty("projected_initial_margin")
  private String projectedInitialMargin;

  /**
   * Maintenance margin of the whole portfolio now, in `settlement_currency`. Empty when unknown,
   * which is not zero.
   */
  @JsonProperty("current_maintenance_margin")
  private String currentMaintenanceMargin;

  /**
   * Maintenance margin of the whole portfolio with this order, as estimated by the venue's order
   * simulation, in `settlement_currency`. Empty when unknown, which is not zero.
   */
  @JsonProperty("projected_maintenance_margin")
  private String projectedMaintenanceMargin;

  /**
   * Funds available for new orders now, in `settlement_currency`. Empty when unknown, which is not
   * zero.
   */
  @JsonProperty("current_available_funds")
  private String currentAvailableFunds;

  /**
   * Funds available for new orders with this order, as estimated by the venue's order simulation,
   * in `settlement_currency`. The simulation does not include option premium, so this can differ
   * from the value after the fill. Empty when unknown, which is not zero.
   */
  @JsonProperty("projected_available_funds")
  private String projectedAvailableFunds;

  /**
   * Initial margin divided by margin balance, multiplied by 100 (\"7.9\" means 7.9%), now. Empty
   * when unknown.
   */
  @JsonProperty("current_initial_margin_ratio")
  private String currentInitialMarginRatio;

  /**
   * Initial margin divided by margin balance, multiplied by 100 (\"7.9\" means 7.9%), with this
   * order, as estimated by the venue's order simulation. Empty when unknown.
   */
  @JsonProperty("projected_initial_margin_ratio")
  private String projectedInitialMarginRatio;

  /**
   * Maintenance margin divided by margin balance, multiplied by 100 (\"7.9\" means 7.9%), now.
   * Empty when unknown.
   */
  @JsonProperty("current_maintenance_margin_ratio")
  private String currentMaintenanceMarginRatio;

  /**
   * Maintenance margin divided by margin balance, multiplied by 100 (\"7.9\" means 7.9%), with this
   * order, as estimated by the venue's order simulation. Empty when unknown.
   */
  @JsonProperty("projected_maintenance_margin_ratio")
  private String projectedMaintenanceMarginRatio;

  public VenueMarginPreview() {}

  public VenueMarginPreview(Builder builder) {
    this.settlementCurrency = builder.settlementCurrency;
    this.orderMargin = builder.orderMargin;
    this.currentInitialMargin = builder.currentInitialMargin;
    this.projectedInitialMargin = builder.projectedInitialMargin;
    this.currentMaintenanceMargin = builder.currentMaintenanceMargin;
    this.projectedMaintenanceMargin = builder.projectedMaintenanceMargin;
    this.currentAvailableFunds = builder.currentAvailableFunds;
    this.projectedAvailableFunds = builder.projectedAvailableFunds;
    this.currentInitialMarginRatio = builder.currentInitialMarginRatio;
    this.projectedInitialMarginRatio = builder.projectedInitialMarginRatio;
    this.currentMaintenanceMarginRatio = builder.currentMaintenanceMarginRatio;
    this.projectedMaintenanceMarginRatio = builder.projectedMaintenanceMarginRatio;
  }

  public String getSettlementCurrency() {
    return settlementCurrency;
  }

  public void setSettlementCurrency(String settlementCurrency) {
    this.settlementCurrency = settlementCurrency;
  }

  public String getOrderMargin() {
    return orderMargin;
  }

  public void setOrderMargin(String orderMargin) {
    this.orderMargin = orderMargin;
  }

  public String getCurrentInitialMargin() {
    return currentInitialMargin;
  }

  public void setCurrentInitialMargin(String currentInitialMargin) {
    this.currentInitialMargin = currentInitialMargin;
  }

  public String getProjectedInitialMargin() {
    return projectedInitialMargin;
  }

  public void setProjectedInitialMargin(String projectedInitialMargin) {
    this.projectedInitialMargin = projectedInitialMargin;
  }

  public String getCurrentMaintenanceMargin() {
    return currentMaintenanceMargin;
  }

  public void setCurrentMaintenanceMargin(String currentMaintenanceMargin) {
    this.currentMaintenanceMargin = currentMaintenanceMargin;
  }

  public String getProjectedMaintenanceMargin() {
    return projectedMaintenanceMargin;
  }

  public void setProjectedMaintenanceMargin(String projectedMaintenanceMargin) {
    this.projectedMaintenanceMargin = projectedMaintenanceMargin;
  }

  public String getCurrentAvailableFunds() {
    return currentAvailableFunds;
  }

  public void setCurrentAvailableFunds(String currentAvailableFunds) {
    this.currentAvailableFunds = currentAvailableFunds;
  }

  public String getProjectedAvailableFunds() {
    return projectedAvailableFunds;
  }

  public void setProjectedAvailableFunds(String projectedAvailableFunds) {
    this.projectedAvailableFunds = projectedAvailableFunds;
  }

  public String getCurrentInitialMarginRatio() {
    return currentInitialMarginRatio;
  }

  public void setCurrentInitialMarginRatio(String currentInitialMarginRatio) {
    this.currentInitialMarginRatio = currentInitialMarginRatio;
  }

  public String getProjectedInitialMarginRatio() {
    return projectedInitialMarginRatio;
  }

  public void setProjectedInitialMarginRatio(String projectedInitialMarginRatio) {
    this.projectedInitialMarginRatio = projectedInitialMarginRatio;
  }

  public String getCurrentMaintenanceMarginRatio() {
    return currentMaintenanceMarginRatio;
  }

  public void setCurrentMaintenanceMarginRatio(String currentMaintenanceMarginRatio) {
    this.currentMaintenanceMarginRatio = currentMaintenanceMarginRatio;
  }

  public String getProjectedMaintenanceMarginRatio() {
    return projectedMaintenanceMarginRatio;
  }

  public void setProjectedMaintenanceMarginRatio(String projectedMaintenanceMarginRatio) {
    this.projectedMaintenanceMarginRatio = projectedMaintenanceMarginRatio;
  }

  public static class Builder {
    private String settlementCurrency;

    private String orderMargin;

    private String currentInitialMargin;

    private String projectedInitialMargin;

    private String currentMaintenanceMargin;

    private String projectedMaintenanceMargin;

    private String currentAvailableFunds;

    private String projectedAvailableFunds;

    private String currentInitialMarginRatio;

    private String projectedInitialMarginRatio;

    private String currentMaintenanceMarginRatio;

    private String projectedMaintenanceMarginRatio;

    public Builder settlementCurrency(String settlementCurrency) {
      this.settlementCurrency = settlementCurrency;
      return this;
    }

    public Builder orderMargin(String orderMargin) {
      this.orderMargin = orderMargin;
      return this;
    }

    public Builder currentInitialMargin(String currentInitialMargin) {
      this.currentInitialMargin = currentInitialMargin;
      return this;
    }

    public Builder projectedInitialMargin(String projectedInitialMargin) {
      this.projectedInitialMargin = projectedInitialMargin;
      return this;
    }

    public Builder currentMaintenanceMargin(String currentMaintenanceMargin) {
      this.currentMaintenanceMargin = currentMaintenanceMargin;
      return this;
    }

    public Builder projectedMaintenanceMargin(String projectedMaintenanceMargin) {
      this.projectedMaintenanceMargin = projectedMaintenanceMargin;
      return this;
    }

    public Builder currentAvailableFunds(String currentAvailableFunds) {
      this.currentAvailableFunds = currentAvailableFunds;
      return this;
    }

    public Builder projectedAvailableFunds(String projectedAvailableFunds) {
      this.projectedAvailableFunds = projectedAvailableFunds;
      return this;
    }

    public Builder currentInitialMarginRatio(String currentInitialMarginRatio) {
      this.currentInitialMarginRatio = currentInitialMarginRatio;
      return this;
    }

    public Builder projectedInitialMarginRatio(String projectedInitialMarginRatio) {
      this.projectedInitialMarginRatio = projectedInitialMarginRatio;
      return this;
    }

    public Builder currentMaintenanceMarginRatio(String currentMaintenanceMarginRatio) {
      this.currentMaintenanceMarginRatio = currentMaintenanceMarginRatio;
      return this;
    }

    public Builder projectedMaintenanceMarginRatio(String projectedMaintenanceMarginRatio) {
      this.projectedMaintenanceMarginRatio = projectedMaintenanceMarginRatio;
      return this;
    }

    public VenueMarginPreview build() {
      return new VenueMarginPreview(this);
    }
  }
}
