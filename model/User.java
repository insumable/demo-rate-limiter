package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import enums.UserTier;

@Getter
@AllArgsConstructor
public class User {
    private final String userId;
    private final UserTier tier;
}