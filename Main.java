package editor;

import editor.core.TextEditor;
import editor.facade.EditorFacade;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception {
        TextEditor core = new TextEditor();
        EditorFacade ui = new EditorFacade(core);

        ui.setFormat("plain");
        ui.addProcessor("trim");
        ui.attachDefaultObservers("autosave.txt");

        System.out.println("Mini Text Editor (Strategy + Observer + Facade + Adapter + Decorator)");
        System.out.println("Commands:");
        System.out.println(":type <text> | :format <plain|bold|italic|underline> | :proc <none|trim|upper>");
        System.out.println(":save <file> | :storage <local|adapter> | :show | :quit");

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        while (true) {
            System.out.print("> ");
            String line = br.readLine();
            if (line == null) break;
            if (line.startsWith(":type ")) {
                ui.type(line.substring(6));
            } else if (line.startsWith(":format ")) {
                ui.setFormat(line.substring(8).trim());
            } else if (line.startsWith(":proc ")) {
                String p = line.substring(6).trim();
                if ("none".equalsIgnoreCase(p)) ui.addProcessor("none");
                else ui.addProcessor(p);
            } else if (line.startsWith(":save ")) {
                ui.save(line.substring(6).trim());
            } else if (line.startsWith(":storage ")) {
                String s = line.substring(9).trim();
                if ("adapter".equalsIgnoreCase(s)) ui.useAdapterStorage();
                else ui.useLocalStorage();
            } else if (line.equals(":show")) {
                System.out.println(ui.readAll());
            } else if (line.equals(":quit")) break;
            else {
                System.out.println("Unknown. Try :type, :format, :proc, :save, :storage, :show, :quit");
            }
        }
        System.out.println("Bye.");
    }
}
