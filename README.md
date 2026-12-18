[![][ButlerImage]][homepage] 

# About

This is the source repository for the **Filesystem List Parameter** plugin for Jenkins.
This plugin provides a build parameter with a value from objects names in filesystem like folders, symlinks or files.

For more information see the [homepage].


# Change Log

##### Version 0.0.19 (December 18 2026)
- Migrate Commons Lang 3
- [JENKINS-76561](https://issues.jenkins.io/browse/JENKINS-76561) List each file once when sorting by last modified date
- [JENKINS-31123](https://issues.jenkins.io/browse/JENKINS-31123) Document optional alphanumeric ordering

##### Version 0.0.18 (January 19, 2026)
- Dependency updates.

##### Version 0.0.17 (February 18, 2025)
- Remove administrative monitor "reminder to configure allowed base dirs".
- Fix allowed base dirs feature:
  - Remove userContent directory check for nodes
- Dependency updates


##### Version 0.0.16 (December 05, 2024)

- Bugfix supporting jenkins cli and buildWithParameters POSTs [JENKINS-60978](https://issues.jenkins.io/browse/JENKINS-60978)
  - buildWithParameters: Note that the & will need to be escaped, or the whole URL quoted, if using a Unix shell script.
- Activate renovating depandabot

##### Version 0.0.15 (November 23, 2024)

- Add allowed base dirs feature: 
  - Create a list of base dirs configured in manage/configure page.
  - The path within the plugin's job config will be checked against the allowed base dirs list.
  - Default is userContent directory for built-in or nodes
  - An administrative monitor is activated as reminder to configure allowed base dirs.

##### Version 0.0.14 (September 19, 2024)

-   Job DSL issue [JENKINS-73698](https://issues.jenkins.io/browse/JENKINS-73698)
 
##### Version 0.0.13 (September 12, 2024)

-   Small bugfix - Node Name parameter not stored in Freestyle jobs [JENKINS-73698](https://issues.jenkins.io/browse/JENKINS-73698)

##### Version 0.0.12 (July 23, 2024)

-   Small bugfix - After adding the parameter to a job, other parameters/steps can't be added [JENKINS-73159](https://issues.jenkins.io/browse/JENKINS-73159)

##### Version 0.0.11 (March 16, 2024)

-   Generate Declarative Directive now available for plugin [JENKINS-66336](https://issues.jenkins.io/browse/JENKINS-66336)

##### Version 0.0.10 (February 29, 2024)

-   Fix IllegalStateException: Refusing to load the Jenkins test harness in production [JENKINS-72789](https://issues.jenkins.io/browse/JENKINS-72789)

##### Version 0.0.9 (December 30, 2023)

-   Added **includePathInValue** option by [allancth](https://github.com/jenkinsci/filesystem-list-parameter-plugin/commits?author=allancth).
-   Added **default value**. Pre-select element if it is in the objects list.
-   Update versions, formatting a.s.o.

##### Version 0.0.8 (July 06, 2022)

-   Security issue:
    [SECURITY-2716 - Stored XSS vulnerability](https://www.jenkins.io/security/advisory/2022-06-22/#SECURITY-2784)

##### Version 0.0.7 (March 18, 2021)

-   Merge PullRequest:
    [Added multi select option](https://github.com/jenkinsci/filesystem-list-parameter-plugin/pull/5)

##### Version 0.0.6 (February 16, 2020)

-   Small bugfix - Rebuild issue
    [JENKINS-60497](https://issues.jenkins-ci.org/browse/JENKINS-60497)

##### Version 0.0.5 (March 23, 2019)

-   Add Slave support.  

##### Version 0.0.4 (February 23, 2018)

-   Compatibility changes [JENKINS-49649](https://issues.jenkins-ci.org/browse/JENKINS-49649) -
    Getting issue details... STATUS

##### Version 0.0.3 (September 5, 2014)

-   Small bugfix
    [JENKINS-24586](https://issues.jenkins-ci.org/browse/JENKINS-24586)

##### Version 0.0.2 (June 1, 2014)

-   Add regular expression exclude and include filter for filesystem objects  
    -   **Include** and **exclude pattern** - regular expression to
        filter filesystem objects
        -   Regular expression will be checked with
            "java.util.regex.Pattern.compile(regex)"

##### Version 0.0.1 (March 31, 2014)

-   Initial release

The filesystem-list-parameter-plugin lists file system object names of a
directory. One of the object names can be selected as build parameter.
In addition the objects can be filtered: ALL, DIRECTORY, FILE, SYMLINK.
The order of the list can be reversed.

-   **Name** and **Description** should be clear
-   **Path** to the directory to select filesystem objects
-   **Default value** to pre-select an element from objects list
-   **Filesystem object type** - filter for type of the file system
    objects that can be selected.
-   **Sort by last modified date** - If true, the list of the parameter
    values will be sorted by last modified file attribute. Default order
    is alphabetic sort by parameter value.
-   **Sort alphanumerically** - Compare numbers in names by value so
    `build2` precedes `build10`. This option is off by default.
    Sorting by last modified date takes precedence when both are selected.
-   **Sort in reverse order** - If true, the list of the parameter
    values will be sorted in reverse order.
-   **includePathInValue** - If true, the path will be prepended to the 
    value(s).


# Purpose

The plugin was designed to support the manual choice of delivery or deployment artefacts. E.g. deploy a defined version of a build package to UAT.. 
 

# Raise Issues

You are welcome if you find any bug or you want to request a change. Please take a look for:
[Report an issue](https://wiki.jenkins.io/display/JENKINS/How+to+report+an+issue).

When creating a ticket in the [Jenkins JIRA](https://issues.jenkins-ci.org/)
system, select the component `filesystem-list-parameter-plugin`.

# Source
The source code can be found on
[GitHub](https://github.com/jenkinsci/filesystem-list-parameter-plugin). Fork us!

# Contributing

Contributions are welcome! Check out the
[open tickets](https://issues.jenkins-ci.org/browse/JENKINS-56125?jql=project%20%3D%20JENKINS%20AND%20status%20in%20(Open%2C%20Reopened)%20AND%20component%20%3D%20filesystem-list-parameter-plugin)
for this plugin in JIRA.


[ButlerImage]: https://jenkins.io/sites/default/files/jenkins_logo.png
[homepage]: https://plugins.jenkins.io/filesystem-list-parameter-plugin

