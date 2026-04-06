package no.uib.inf101.sem2.platformers;

import javax.swing.JFrame;

import no.uib.inf101.sem2.platformers.controller.PlatformersController;
import no.uib.inf101.sem2.platformers.eventBus.EventBus;
import no.uib.inf101.sem2.platformers.model.PlatformersModel;
import no.uib.inf101.sem2.platformers.view.PlatformersView;

public class PlatformersMain {
  public static void main(String[] args) {
    EventBus eventBus = new EventBus();
    PlatformersModel model = new PlatformersModel(eventBus);
    PlatformersView view = new PlatformersView(model, eventBus);
    new PlatformersController(model, view, eventBus);

    JFrame frame = new JFrame();
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setTitle("SuperSnozzi");
    frame.setContentPane(view);
    frame.pack();
    frame.setVisible(true);
  }
}
