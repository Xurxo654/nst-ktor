# 26-11-12
## Introduction
This is my attempt to make the naughty stuff and things api utilizing kotlin and Ktor. Although I still need to make a lot of decisions regarding the tagging system, I wanted to get the project started as I learn more about Ktor. Over the course of working on this, I expect a lot to change and that is alright. One of my goals in this project is to maintain a requirements document to keep track of what I need the api to do. These requirements will start from the endpoints and work their way through implementation. I will use placeholders and static data while developing the dynamic way data will be processed by the system. This will hopefully lead to a very testable system and ultimately a well-defined db schema before I make a database.
## Progress
- Started requirements for Studio
- Started Implementation and testing for studio requirements 
# 26-11-14
## Progress
- Added a post endpoint to studios
  - to support this I created a `StudioRepository`interface and a list based implementation for it
  - I also added the dependency injection plugin to support injection the `StudioRepository` into `Routing.kt`
- Created the requirement "post endpoint should not allow creation of duplicate studio codes"
- Added test for requirement "post endpoint should not allow creation of duplicate studio codes"
- Refactored studios POST endpoint to prevent creation of duplicate studio codes
  - refactored ListStudioRepository to throw an `IllegalArgumentException` when there is an existing studio with the code of the new studio
  - refactored `Routing.kt` to catch an `IllegalArgumentException`
- Added test for requirement "Application needs a get endpoint to retrieve a single studio"
- Implemented code for "Application needs a get endpoint to retrieve a single studio"
  - refactored Studio repository to add `getByCode()`
  - added `studios\{code}` endpoint
# 26-11-15
## Research
While writing the requirements for `Scene` I was thinking about how to handle imprecise dates for when I only know the year or month and year that a scene was released. I found that a way to handle this is to store the release date but also have a second field that tracks the precision (year, month, day). When the day is not know the date uses the first of the month in the date field and then records that month is the most precise part of the date. When a month is not know, the date defaults to january 1 of the year and year is recorded as the most precise date known.
## Progress
- Started writing basic requirements for `Scene`
- Created `Scene` class
- Created get single scene endpoint
- Added requirement that `Scene` needs unique ID
- Implemented unique ID on `Scene`
- refactored get scene by id test
- refactored routing to return updated scene
# 26-11-16
## Progress
- Added and implemented requirement: Application needs a get endpoint to retrieve all scenes
- Added requirements for creating a scene
- created tests for creating a scene
# 26-11-18
## Research
While trying to make a simple list based implementation of my `SceneRepository` I discovered a challenge with mocking data. In practice, the `SceneRepository` won't store the `Studio` but store the `studioCode` as a foreign key. In order to simulate this I had to create a `SceneDAO` class and convert that to a `Scene` by using both the `SceneRepository` and `StudioRepository`
## Progress
- Created `SceneRepository` Interface
- Implemented `SceneRepository` on `ListSceneRepository`
- Refactored tests to accommodate `SceneRepository`
- Created test for POST scenes with optional fields creates scene
- Implemented scenes POST method
# 26-11-25
## Research
While performing the refactor of `Routing` I first tried to resolve the repositories in the new `xxRoutes` files but that would have required making the functions suspend. 
I found a simple solution that involved using a property delegate.
But ultimately decided to stick with resolving the DI in my `Routing` file and passing them to the `xxRoutes`.
I chose this approach because it kept my DI in a single place, and I was worried that the property delegate approach might need more set up when testing the code.
```kotlin
// example of property delegate
fun Route.studioRoutes() {
    val repository: StudioRepository by application.dependicies
    
    route("/studios") {
        get { call.respond(repository.allStudios())}
    }
}
```
PATCH is the appropriate endpoint for partially updating an endpoint.
Decided the current approach to updating will be to utilize an update request with nullable properties. I'll treat null as not being updated and empty strings as a trigger to update the field to null.
## Progress
- Implemented no duplicate titles per studio requirement
- Refactored Routing to domain specific files
- Added Scene update requirement
- Refactored Tests to split scene and studio tests into separate files
- Wrote tests for updating fields with values
- Implemented method for updating properties of scene
# 26-11-26
## Progress
- Added requirement to be able to delete scenes
- Created test for delete
- Implemented delete method on scenes
- Created base requirements for people
- Refactored code into packages for better organization
- Refactored test code
- Created Get and post tests for people
# 26-11-28
## Progress
- Created tests for patch and delete endpoints on people
- Implemented people endpoints
- Optimized imports on `SceneTest`
- Refactored `SceneDAO` to utilize helper function
# 26-11-29
## Progress
- created requirements for media
- created media data type
# 26-12-01
## Progress
- Created models for media to support tests
- Created tests for media requirements
- Media endpoints implemented
- fixed error in media tests
# 26-12-3
## Research
Trying to figure out my classification system for what is in the media has been the big challenge every iteration of this application. I've tried different structured entities, flat tags, categorized tags and hierarchical tags. When I tried structured entities I found that I ended up with too many sparsely populated fields. Flat and categorized tags had too much repetition as I was adding variations of the same tag to cover the right level of detail. That led me to hierarchical tags which helped with the repetition but put a lot of burden on how tags could be related to each other. It ultimately had all of the flat tags assigned to entities in the background too.

This time I am going to try a hybrid approach. Structured entities and properties for common consistent details and tags for less common or varied details. For instance a person hair entity would have properties like length and primary color and use tags for style. They could be used in combination as well. Hair color could have a property exotic that captures all unnatural hair colors and a tag for blue hair or green hair. Then if the tag become prevalent enough it can be migrated into a property later.

The next challenge is to start coming up with my starting entities and their properties.
## Progress
- created requirements for tag and person media
- started writing tests for tag
# 26-12-4
## Progress
- finished writing tests for tag
# 26-12-5
## Decisions
Person Media is a join that is going to evolve over time so I determined it is best to start with the bare essentials for the class and will add as I come up with the additional requirements. The overall requirements will just slow me down. The key is to allow for this evolution over time. For testing I'll need to test the minimum to confirm appropriate behavior. A full test of the object should also be incorporated to that I can ensure it is unaffected by the changes. that will be one test that needs to update as the class grows.
## Progress
- implemented tag requirements
- Created base tests for `PersonMedia`
- Created hair structured entity
# 26-12-08
## Decisions
Rather than get bogged down by the tagging details now, I want to move on to the media storage and serving. Then I can get into using the core features of the app and building and refining the tagging system as I go. starting simple and structuring as common tags develop. I'm going to start with a development implementation of the storage service that stores the files locally.
## Progress
- started requirements for file storage or media
# 26-12-19
## Progress
- Created requirements for image file endpoint
- Created test for image file endpoint
# 26-12-20
## Progress
- implemented default image endpoint
- fixed bugs in test
- Created storage service for handling image get requests
- Refactored ImageRoutes to use StorageService
- Created Media Repository to better match database implementation
- Refactored MediaRoutes to use Media Repository
## ToDo
- Update tests of MediaRoutes post endpoints
# 26-12-21
## Progress
- updated tests of MediaRoutes based on new approach
# 26-12-25
## Update
I've spent the last few day getting the front end up and running in KMP and have it a point where I want to actually persist some data and work on the connection of the front end to the backend. Therefore, I decided it was time to start actually using a database
## Progress
- added exposed and set up studios repository
- created a postgres database
- created a seed file for the studios table in postgres database
- changed the port the app runs on so it doesn't collide with other apps
# 26-12-26
## Update
Continuing to work with the front end the need for more robust error handling has arisen. Specifically, I need a way to communicate to the frontend what fields of a form are not valid.
This can be accomplished by returning a data class with the bad request response that the frontend can process.
## Progress
- Added new error handling requirements
- Created FormError class
- updated duplicate studio code test
- implemented new error message on studio post endpoint
# 26-12-26
## Progress
- Updated Errors
# 26-12-30
## Progress
- added requirement that studios cannot have the same name
- Created test for new requirement
- Implemented no duplicate studio name requirement
# 26-12-31
## Progress
- defined requirements for date util
- created date util
- created people database table
- created `PeopleRepository` Interface
- created `ListPeopleRepository` Implementation
- Refactored `PeopleRoutes` to use `PeopleRepository`