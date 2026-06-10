package com.facient.cx.auth.utils;


import com.facient.cx.auth.model.dto.RoleDTO;
import com.facient.cx.auth.model.dto.UserDTO;
import com.facient.cx.auth.model.entity.Role;
import com.facient.cx.auth.model.entity.User;

public class UserMapper {

    public static UserDTO toDTO(User user) {

        return new UserDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getPhone(),
                user.getIsActive(),
                user.getIsVerified(),
                user.getLastLoginAt(),
                toDTO(user.getRole())
        );
    }

    private static RoleDTO toDTO(Role role) {

        return new RoleDTO(role.getId(),
                          role.getName());
    }

    /*public static UserPersonalDetailsDTO toDTO(UserPersonalDetails userPersonalDetails) {

        return new UserPersonalDetailsDTO(
                userPersonalDetails.getFullName(),
                userPersonalDetails.getDob(),
                userPersonalDetails.getGender(),
                userPersonalDetails.getMaritalStatus(),
                userPersonalDetails.getNationality(),
                userPersonalDetails.getBio(),
                userPersonalDetails.getAbout(),
                userPersonalDetails.getProfileImageUrl(),
                userPersonalDetails.getCoverImageUrl());
    }

    public static List<UserSkillDTO> toSkillDTO(List<UserSkill> skills) {
        if (skills == null) {
            return Collections.emptyList();
        }

        return skills.stream()
                .map(skill -> new UserSkillDTO(
                        skill.getId(),
                        skill.getSkillName(),
                        skill.getProficiencyLevel(),
                        skill.getYearsOfExperience(),
                        skill.getLastUsedDate()
                )).sorted(Comparator.comparing(UserSkillDTO::yearsOfExperience).reversed()).toList();
    }

    public static UserSkillDTO toUserSkillDTO(UserSkill skill) {

        return new UserSkillDTO(
                        skill.getId(),
                        skill.getSkillName(),
                        skill.getProficiencyLevel(),
                        skill.getYearsOfExperience(),
                        skill.getLastUsedDate()
                );
    }

    public static List<UserMediaDTO> toMediaDTO(List<? extends UserMedia> media) {
        if (media == null) {
            return Collections.emptyList();
        }
        return media.stream()
                .map(userMedia -> new UserMediaDTO(
                        userMedia.getId(),
                        userMedia.getMediaType(),
                        userMedia.getMediaCategory(),
                        userMedia.getFileName(),
                        userMedia.getOriginalFileName(),
                        userMedia.getFileUrl(),
                        userMedia.getThumbnailUrl(),
                        userMedia.getFileExtension(),
                        userMedia.getMimeType(),
                        userMedia.getFileSize(),
                        userMedia.getDescription(),
                        userMedia.getTags(),
                        userMedia.getVisibility(),
                        userMedia.getIsProfilePicture(),
                        userMedia.getIsCoverPicture(),
                        userMedia.getIsActive(),
                        userMedia.getUploadedAt(),
                        userMedia.getLastUsedAt()
                ))
                .toList();
    }

    public static List<UserEducationDTO> toEduDTO(List<UserEducation> educations) {
        return educations.stream()
                .map(education -> new UserEducationDTO(
                        education.getId(),
                        education.getDegree(),
                        education.getSpecialization(),
                        education.getCollegeName(),
                        education.getUniversityName(),
                        education.getStartYear(),
                        education.getEndYear(),
                        education.getPercentage()
                ))
                .sorted(Comparator.comparing(UserEducationDTO::endYear).reversed()).toList();
    }

    public static List<UserAddressDTO> toAddressDTO(List<UserAddress> addresses) {
        LOGGER.info("toAddressDTO called.");
        return addresses.stream()
                .map(address -> new UserAddressDTO(
                        address.getUser().getId(),
                        address.getAddressType(),
                        address.getAddressLine1(),
                        address.getAddressLine2(),
                        address.getCity(),
                        address.getState(),
                        address.getCountry(),
                        address.getPincode()
                )).distinct()
                .toList();
    }

    public static List<UserExperienceDTO> toExpDTO(List<UserExperience> experiences) {
        return experiences .stream()
                .map(exp -> new UserExperienceDTO(
                        exp.getId(),
                        exp.getCompanyName(),
                        exp.getDesignation(),
                        exp.getEmploymentType(),
                        exp.getStartDate(),
                        exp.getEndDate(),
                        exp.getCurrentlyWorking(),
                        exp.getDescription()
                )).sorted(Comparator.comparing(UserExperienceDTO::startDate).reversed()).toList();
    }*/
}
