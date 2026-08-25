package com.karthik.newsportal.core.models;

import java.util.List;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
    adaptables = Resource.class,
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class EmpModel {

    @ValueMapValue
    private String name;

    @ChildResource(name = "children")
    private List<ChildModel> children;

    public String getName() {
        return name;
    }

    public List<ChildModel> getChildren() {
        return children;
    }
}