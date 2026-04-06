package no.uib.inf101.sem2.platformers.eventBus;

public interface EventHandler {
  /**
   * Handles a task asked for by the listener
   * 
   * @param event the event that is asked to be handled
   */
  void handle(RepaintEvent event);
}
