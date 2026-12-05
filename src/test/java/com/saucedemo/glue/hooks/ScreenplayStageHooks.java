package com.saucedemo.glue.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import java.util.Locale;

/**
 * Prepares a fresh Screenplay stage for every scenario. {@link OnStage} is
 * thread-local, so this is safe when scenarios run in parallel.
 *
 * <p>{@link OnlineCast} gives each actor a Serenity-managed browser
 * ({@code BrowseTheWeb}); the actor name can be set with an {@code @actor:Name} tag.
 */
public class ScreenplayStageHooks {

    private static final String DEFAULT_ACTOR = "User";
    private static final String ACTOR_TAG_PREFIX = "@actor:";

    @Before(order = 0)
    public void setTheStage(Scenario scenario) {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled(actorNameFor(scenario));
    }

    @After
    public void drawTheCurtain() {
        OnStage.drawTheCurtain();
    }

    private static String actorNameFor(Scenario scenario) {
        return scenario.getSourceTagNames().stream()
                .filter(tag -> tag.toLowerCase(Locale.ROOT).startsWith(ACTOR_TAG_PREFIX))
                .map(tag -> tag.substring(ACTOR_TAG_PREFIX.length()).trim())
                .filter(name -> !name.isBlank())
                .findFirst()
                .orElse(DEFAULT_ACTOR);
    }
}
