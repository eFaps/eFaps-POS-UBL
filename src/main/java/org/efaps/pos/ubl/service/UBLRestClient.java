/*
 * Copyright © 2003 - 2024 The eFaps Team (-)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.efaps.pos.ubl.service;

import org.efaps.pos.client.AbstractRestClient;
import org.efaps.pos.config.ConfigProperties;
import org.efaps.pos.sso.SSOClient;
import org.efaps.pos.ubl.ConfigProps;
import org.efaps.pos.ubl.dtos.EInvoiceDto;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient.Builder;

@Service
public class UBLRestClient
    extends AbstractRestClient
{

    private final ConfigProps localConfigProps;

    public UBLRestClient(final Builder restClientBuilder,
                         final MongoTemplate mongoTemplate,
                         final ConfigProperties config,
                         final SSOClient ssoClient,
                         final ConfigProps localConfigProps)
    {
        super(restClientBuilder, mongoTemplate, config, ssoClient, config.getEFaps().getBaseUrl());
        this.localConfigProps = localConfigProps;
    }

    public String postInvoice(EInvoiceDto dto)
    {
        return getRestClient().post()
                        .uri(uriBuilder(localConfigProps.getUblPath()))
                        .body(dto)
                        .retrieve()
                        .body(String.class);
    }

}
