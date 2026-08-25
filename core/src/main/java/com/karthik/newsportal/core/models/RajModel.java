package com.karthik.newsportal.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class)
public class RajModel {

    @ValueMapValue
    private String[] mulText;

    public String[] getMulText() {
        return mulText;
    }
}