package com.acme.catchup.platform.news.domain.services;

import com.acme.catchup.platform.news.domain.model.commands.CreateFavoriteSourceCommand;
import com.acme.catchup.platform.news.domain.model.aggregates.FavoriteSource;

import java.util.Optional;

public interface FavoriteSourceCommandService {

    Optional<FavoriteSource> handle(CreateFavoriteSourceCommand command);
}
