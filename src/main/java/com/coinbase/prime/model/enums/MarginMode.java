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
 * MarginMode is a portfolio's margin mode for one settlement currency. - MARGIN_MODE_UNSPECIFIED:
 * The margin mode is unknown. - MARGIN_MODE_SEGREGATED_SM: Segregated standard margin: the currency
 * is margined on its own, using standard margin. - MARGIN_MODE_SEGREGATED_PM: Segregated portfolio
 * margin: the currency is margined on its own, using portfolio margin. - MARGIN_MODE_CROSS_SM:
 * Cross standard margin: the currency is margined together with the portfolio's other cross
 * currencies, using standard margin. - MARGIN_MODE_CROSS_PM: Cross portfolio margin: the currency
 * is margined together with the portfolio's other cross currencies, using portfolio margin.
 */
public enum MarginMode {
  /** Segregated standard margin: the currency is margined on its own, using standard margin. */
  MARGIN_MODE_SEGREGATED_SM,
  /** Segregated portfolio margin: the currency is margined on its own, using portfolio margin. */
  MARGIN_MODE_SEGREGATED_PM,
  /**
   * Cross standard margin: the currency is margined together with the portfolio's other cross
   * currencies, using standard margin.
   */
  MARGIN_MODE_CROSS_SM,
  /**
   * Cross portfolio margin: the currency is margined together with the portfolio's other cross
   * currencies, using portfolio margin.
   */
  MARGIN_MODE_CROSS_PM
}
