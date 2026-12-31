# Studios
- [x] Application needs a studio data type
- [x] Studio data type should have a name, a unique shortcode
- [x] Application needs a post endpoint to create studio
- [x] post endpoint should not allow creation of duplicate studio codes
  - [x] application should return an error that the code already exists
- [x] post endpoint should not allow creation of duplicate studio names
  - [x] application should return an error that the name already exists
- [x] Application needs a get endpoint to retrieve all studios
- [x] Application needs a get endpoint to retrieve a single studio
# Scene
- [x] Application needs a data type for representing Scenes
- [x] Scene datatype should have a title
- [x] Scene datatype should have a description
- [x] Scene datatype should have a studio
- [x] Scene datatype should have a rating
- [x] Scene datatype should have a release date as a string following ISO 8601 partial strings (2019, 2019-03, 2019-03-14)
- [x] Scene datatype should have a unique ID
- [x] Application needs a get endpoint to retrieve a single scene by ID
- [x] Application needs a get endpoint to retrieve all scenes
- [x] Application needs a post endpoint to create a scene
  - [x] at a minimum the post method requires a title and a studio
  - [x] the post endpoint can also accept release date, description, rating
  - [x] A scene from a studio cannot have the same title as another scene from the same studio
- [x] Application should have a PATCH endpoint to allow updating description, rating and release date
- [x] Application should have a DELETE endpoint to delete a scene
# Person
- [x] Application needs a data type for representing people
- [x] Person datatype should have a name
- [x] Person datatype should have a birthdate
- [x] Person datatype should have a birth country
- [x] Person datatype should have a height
- [x] Person datatype should have an eyeColor
- [x] Application needs a get endpoint to retrieve a single Person by ID
- [x] Application needs a get endpoint to retrieve all people
- [x] application needs a post endpoint to create a person
- [x] application needs a patch endpoint to allow updating people
- [x] application needs a delete endpoint to delete a person
# Media
- [x] Application needs a data type for representing people
- [x] media should have properties
  - [x] type: gif, image, clip
  - [x] original file name and parent folder
  - [x] url
  - [x] rating
  - [x] reviewed
- [x] Application needs a get endpoint to retrieve a single media by ID
- [x] Application needs a get endpoint to retrieve all media
- [x] application needs a patch endpoint to allow updating media
- [x] application needs a delete endpoint to delete a media
- [x] application needs an endpoint to create a new media from a file
- [ ] application needs an endpoint to bulk create media from a folder of files
# Tag
- [x] application needs a tag entity
- [x] application needs a get endpoint to retrieve a single tag by id
- [x] application needs a get endpoint to retrieve all tags
- [x] application needs a get endpoint to retrieve tags by category
- [x] application needs a post endpoint to create a new tag
- [x] application needs a delete endpoint to delete a tag
# Person_Media
- [ ] application needs a data type for a person appearing in media
- [ ] it should track the physical appearance of the person
  - [ ] hair details
  - [ ] breast details
  - [ ] tags
- [ ] application needs a post endpoint to create a person media
  - [ ] Should not create a duplicate for a media and person
- [ ] application needs a patch endpoint to modify a person media
- [ ] application needs a delete endpoint to delete a person media
# File Storage
- [ ] Pictures should be stored as webp
- [ ] Pictures should have a maximum dimension of 1200px
- [ ] Pictures should maintain their aspect ratio
- [ ] Pictures are renamed to {sha}.webp to prevent duplicates
# Image Files Endpoint
- [x] Application needs an endpoint to get image files
- [x] Application should deliver a default file if the requested image file is not found
# Form Errors
- [x] Application needs a data class to capture the validation errors in a post form
# Date Utility
- [x] Should convert a ISO 8601 partial string date into a valid date with an associated precision
- [x] Should convert a date an associated precision into a ISO 8601 partial string
