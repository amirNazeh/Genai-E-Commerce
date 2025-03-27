package net.genai.ecommerce.architecture;

import com.tngtech.archunit.core.domain.JavaAccess;
import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.domain.JavaMethod;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class ComponentDiagramTest {

    @Test
    void generatePlantUmlDiagram() throws IOException {
        System.out.println("✅ Starting ArchUnit test...");

        JavaClasses classes = new ClassFileImporter()
                .importPackages("net.genai.ecommerce");

        System.out.println("📦 Classes found: " + classes.size());

        if (classes.isEmpty()) {
            System.out.println("⚠️ No classes found! Check your base package.");
        }

        List<String> plantUmlLines = new ArrayList<>();
        plantUmlLines.add("@startuml");

        int count = 0;
        Set<String> styled = new HashSet<>();

        for (JavaClass clazz : classes) {
            for (JavaAccess<?> access : clazz.getAccessesFromSelf()) {
                String from = clazz.getSimpleName();
                String to = access.getTargetOwner().getSimpleName();

                // ✅ Only include key architectural layers
                if (
                        (from.endsWith("Controller") && to.endsWith("Service")) ||
                        (from.endsWith("Service") && to.endsWith("Repository"))
                ) {
                    // Add styled nodes only once
                    if (styled.add(from)) {
                        plantUmlLines.add(getStyledNode(from));
                    }
                    if (styled.add(to)) {
                        plantUmlLines.add(getStyledNode(to));
                    }

                    plantUmlLines.add("[" + from + "] --> [" + to + "]");
                    count++;
                }
            }
        }

        plantUmlLines.add("@enduml");

        if (count == 0) {
            System.out.println("⚠️ No filtered class-to-class accesses detected.");
        } else {
            System.out.println("✅ Filtered dependencies found: " + count);
        }

        String outputPath = "target/generated-component-diagram.puml";
        Files.createDirectories(Paths.get("target"));
        Files.write(Paths.get(outputPath), plantUmlLines);

        System.out.println("📄 .puml written to: " + Paths.get(outputPath).toAbsolutePath());
    }

    // 🎨 Apply colors to different component types
    private String getStyledNode(String name) {
        if (name.endsWith("Controller")) {
            return "[" + name + "] #LightBlue";
        } else if (name.endsWith("Service")) {
            return "[" + name + "] #LightGreen";
        } else if (name.endsWith("Repository")) {
            return "[" + name + "] #Wheat";
        } else {
            return "[" + name + "]";
        }
    }

    // @Test
    // void generatePerControllerDiagrams() throws IOException {
    //     System.out.println("✅ Starting ArchUnit per-controller diagram generation...");

    //     JavaClasses classes = new ClassFileImporter()
    //             .importPackages("net.genai.ecommerce");

    //     System.out.println("📦 Classes found: " + classes.size());

    //     for (JavaClass controllerClass : classes) {
    //         if (controllerClass.getSimpleName().endsWith("Controller")) {
    //             String controllerName = controllerClass.getSimpleName();
    //             Set<String> lines = new LinkedHashSet<>();
    //             Set<String> styled = new HashSet<>();
    //             lines.add("@startuml");

    //             int count = 0;

    //             for (JavaAccess<?> access : controllerClass.getAccessesFromSelf()) {
    //                 String service = access.getTargetOwner().getSimpleName();
    //                 if (!service.endsWith("Service")) continue;

    //                 if (styled.add(controllerName)) lines.add(getStyledNode(controllerName));
    //                 if (styled.add(service)) lines.add(getStyledNode(service));
    //                 lines.add("[" + controllerName + "] --> [" + service + "]");
    //                 count++;

    //                 // Add repositories accessed by this service
    //                 Optional<JavaClass> serviceClass = classes.stream()
    //                         .filter(c -> c.getSimpleName().equals(service))
    //                         .findFirst();

    //                 if (serviceClass.isPresent()) {
    //                     for (JavaAccess<?> serviceAccess : serviceClass.get().getAccessesFromSelf()) {
    //                         String repo = serviceAccess.getTargetOwner().getSimpleName();
    //                         if (repo.endsWith("Repository")) {
    //                             if (styled.add(repo)) lines.add(getStyledNode(repo));
    //                             lines.add("[" + service + "] --> [" + repo + "]");
    //                             count++;
    //                         }
    //                     }
    //                 }
    //             }

    //             lines.add("@enduml");

    //             if (count > 0) {
    //                 String dir = "target/diagrams";
    //                 Files.createDirectories(Paths.get(dir));
    //                 Path output = Paths.get(dir, controllerName + "-diagram.puml");
    //                 Files.write(output, lines);
    //                 System.out.println("📄 Diagram written: " + output.toAbsolutePath());
    //             } else {
    //                 System.out.println("⚠️ No connections found for: " + controllerName);
    //             }
    //         }
    //     }
    // }

    // @Test
    // void generateLayeredArchitectureDiagram() throws IOException {
    //     System.out.println("🏗 Generating Layered Architecture Diagram...");
    
    //     JavaClasses classes = new ClassFileImporter()
    //             .importPackages("net.genai.ecommerce");
    
    //     List<String> lines = new ArrayList<>();
    //     lines.add("@startuml");
    //     lines.add("title Layered Architecture");
    
    //     // 🎨 Colored Controller Layer
    //     lines.add("package ControllerLayer #LightBlue {");
    //     classes.stream()
    //             .filter(c -> c.getPackageName().contains("controller"))
    //             .forEach(c -> lines.add("  [" + c.getSimpleName() + "]"));
    //     lines.add("}");
    
    //     // 🎨 Colored Service Layer
    //     lines.add("package ServiceLayer #LightGreen {");
    //     classes.stream()
    //             .filter(c -> c.getPackageName().contains("service"))
    //             .forEach(c -> lines.add("  [" + c.getSimpleName() + "]"));
    //     lines.add("}");
    
    //     // 🎨 Colored Repository Layer
    //     lines.add("package RepositoryLayer #Wheat {");
    //     classes.stream()
    //             .filter(c -> c.getPackageName().contains("repository"))
    //             .forEach(c -> lines.add("  [" + c.getSimpleName() + "]"));
    //     lines.add("}");
    
    //     // 🎨 Colored Model Layer
    //     lines.add("package ModelLayer #MistyRose {");
    //     classes.stream()
    //             .filter(c -> c.getPackageName().contains("model"))
    //             .forEach(c -> lines.add("  [" + c.getSimpleName() + "]"));
    //     lines.add("}");
    
    //     // Add relationships between layers (just to show conceptual flow)
    //     lines.add("ControllerLayer --> ServiceLayer");
    //     lines.add("ServiceLayer --> RepositoryLayer");
    //     lines.add("RepositoryLayer --> ModelLayer");
    
    //     lines.add("@enduml");
    
    //     Files.createDirectories(Paths.get("target/diagrams"));
    //     String outputPath = "target/diagrams/layered-architecture-diagram.puml";
    //     Files.write(Paths.get(outputPath), lines);
    //     System.out.println("📄 Layered architecture diagram written to: " + outputPath);
    // }
    

    // @Test
    // void generatePackageDependencyDiagram() throws IOException {
    //     System.out.println("📦 Generating Package Dependency Diagram...");
    
    //     JavaClasses classes = new ClassFileImporter()
    //             .importPackages("net.genai.ecommerce");
    
    //     Map<String, Set<String>> dependencyMap = new HashMap<>();
    //     Set<String> allPackages = new HashSet<>();
    
    //     for (JavaClass clazz : classes) {
    //         String fromPackage = extractSimplePackage(clazz.getPackageName());
    //         allPackages.add(fromPackage);
    
    //         for (JavaAccess<?> access : clazz.getAccessesFromSelf()) {
    //             String toPackage = extractSimplePackage(access.getTargetOwner().getPackageName());
    
    //             if (!fromPackage.equals(toPackage)) {
    //                 allPackages.add(toPackage);
    //                 dependencyMap.computeIfAbsent(fromPackage, k -> new HashSet<>()).add(toPackage);
    //             }
    //         }
    //     }
    
    //     List<String> lines = new ArrayList<>();
    //     lines.add("@startuml");
    //     lines.add("title Package Dependency Diagram");
    
    //     // 🎨 Define styled nodes for each package
    //     for (String pkg : allPackages) {
    //         lines.add(getStyledPackageNode(pkg));
    //     }
    
    //     // ➡️ Define directional dependencies
    //     for (Map.Entry<String, Set<String>> entry : dependencyMap.entrySet()) {
    //         for (String to : entry.getValue()) {
    //             lines.add("[" + entry.getKey() + "] --> [" + to + "]");
    //         }
    //     }
    
    //     lines.add("@enduml");
    
    //     Files.createDirectories(Paths.get("target/diagrams"));
    //     String outputPath = "target/diagrams/package-dependency-diagram.puml";
    //     Files.write(Paths.get(outputPath), lines);
    
    //     System.out.println("✅ Package dependency diagram written to: " + outputPath);
    // }
    
    // private String extractSimplePackage(String fullPackageName) {
    //     String[] parts = fullPackageName.split("\\.");
    //     return parts.length > 0 ? parts[parts.length - 1] : fullPackageName;
    // }
    
    // // 🎨 Apply color based on package name
    // private String getStyledPackageNode(String pkg) {
    //     switch (pkg) {
    //         case "controller":
    //             return "[" + pkg + "] #LightBlue";
    //         case "service":
    //             return "[" + pkg + "] #LightGreen";
    //         case "repository":
    //             return "[" + pkg + "] #Wheat";
    //         case "model":
    //             return "[" + pkg + "] #MistyRose";
    //         default:
    //             return "[" + pkg + "]";
    //     }
    // }
    
    // @Test
    // void generateSaveCategoryMethodGraph() throws IOException {
    //     System.out.println("🔁 Generating method call graph for CategoryService.saveCategory()...");
    
    //     JavaClasses classes = new ClassFileImporter()
    //             .importPackages("net.genai.ecommerce");
    
    //     Optional<JavaClass> categoryServiceOpt = classes.stream()
    //             .filter(c -> c.getSimpleName().equals("CategoryService"))
    //             .findFirst();
    
    //     if (categoryServiceOpt.isEmpty()) {
    //         System.out.println("❌ CategoryService not found!");
    //         return;
    //     }
    
    //     JavaClass categoryService = categoryServiceOpt.get();
    
    //     // Find the saveCategory method in CategoryService
    //     Optional<JavaMethod> saveCategoryMethodOpt = categoryService.getMethods()
    //             .stream()
    //             .filter(m -> m.getName().equals("saveCategory"))
    //             .findFirst();
    
    //     if (saveCategoryMethodOpt.isEmpty()) {
    //         System.out.println("❌ saveCategory() method not found in CategoryService!");
    //         return;
    //     }
    
    //     JavaMethod saveCategoryMethod = saveCategoryMethodOpt.get();
    
    //     // Prepare to create the diagram
    //     List<String> lines = new ArrayList<>();
    //     lines.add("@startuml");
    //     lines.add("title CategoryService.saveCategory()");
    //     lines.add("actor Developer");
    //     lines.add("[CategoryService] as CategoryServiceActor");
    
    //     Set<String> participants = new HashSet<>();
    
    //     saveCategoryMethod.getAccessesFromSelf().forEach(access -> {
    //         String toClass = access.getTargetOwner().getSimpleName();
    //         String toMethod = access.getTarget().getName() + "()";
    
    //         // Quote class names to handle issues with special characters
    //         toClass = "\"" + toClass + "\"";  // Ensure participant name is quoted properly
    
    //         // Add the accessed class as a participant if it's not already added
    //         if (!participants.contains(toClass)) {
    //             lines.add("participant " + toClass);
    //             participants.add(toClass);
    //         }
    
    //         lines.add("CategoryServiceActor -> " + toClass + " : saveCategory() → " + toMethod);
    //     });
    
    //     lines.add("@enduml");
    
    //     // Write the diagram to a .puml file
    //     String outputPath = "target/diagrams/categoryservice/saveCategory-callgraph.puml";
    //     try {
    //         Files.write(Paths.get(outputPath), lines);
    //         System.out.println("✅ Generated diagram for saveCategory() at: " + outputPath);
    //     } catch (IOException e) {
    //         System.err.println("❌ Failed to write: " + outputPath);
    //     }
    // }
    

    // @Test
    // void generateClassDiagram_CategoryService() throws IOException {
    //     System.out.println("📐 Generating Class Diagram for CategoryService...");

    //     JavaClasses classes = new ClassFileImporter()
    //             .importPackages("net.genai.ecommerce");

    //     Optional<JavaClass> targetOpt = classes.stream()
    //             .filter(c -> c.getSimpleName().equals("CategoryService"))
    //             .findFirst();

    //     if (targetOpt.isEmpty()) {
    //         System.out.println("❌ CategoryService class not found.");
    //         return;
    //     }

    //     JavaClass clazz = targetOpt.get();
    //     List<String> lines = new ArrayList<>();
    //     lines.add("@startuml");
    //     lines.add("title CategoryService Class Diagram");

    //     // Class definition
    //     lines.add("class " + clazz.getSimpleName() + " {");

    //     // Fields
    //     clazz.getFields().forEach(field -> {
    //         String type = field.getRawType().getSimpleName();
    //         String name = field.getName();
    //         String visibility = field.getModifiers().contains("private") ? "-" : "+";
    //         lines.add("  " + visibility + " " + name + " : " + type);
    //     });

    //     // Methods
    //     clazz.getMethods().forEach(method -> {
    //         String name = method.getName();
    //         String returnType = method.getRawReturnType().getSimpleName();
    //         String visibility = method.getModifiers().contains("public") ? "+" : "-";
    //         lines.add("  " + visibility + " " + name + "(): " + returnType);
    //     });

    //     lines.add("}");

    //     lines.add("@enduml");

    //     Files.createDirectories(Paths.get("target/diagrams"));
    //     String outputPath = "target/diagrams/categoryservice-class-diagram.puml";
    //     Files.write(Paths.get(outputPath), lines);

    //     System.out.println("✅ Class diagram for CategoryService written to: " + outputPath);
    // }

    // @Test
    // void generateClassDiagrams_ForAllServices() throws IOException {
    //     System.out.println("🧩 Generating class diagrams for all *Service classes...");
    
    //     JavaClasses classes = new ClassFileImporter()
    //             .importPackages("net.genai.ecommerce");
    
    //     int diagramCount = 0;
    
    //     for (JavaClass clazz : classes) {
    //         if (!clazz.getSimpleName().endsWith("Service")) continue;
    
    //         String className = clazz.getSimpleName();
    //         List<String> lines = new ArrayList<>();
    //         lines.add("@startuml");
    //         lines.add("title " + className + " Class Diagram");
    
    //         lines.add("class " + className + " {");
    
    //         // Fields
    //         clazz.getFields().forEach(field -> {
    //             String visibility = field.getModifiers().contains("private") ? "-" : "+";
    //             String fieldType = field.getRawType().getSimpleName();
    //             lines.add("  " + visibility + " " + field.getName() + " : " + fieldType);
    //         });
    
    //         // Methods
    //         clazz.getMethods().forEach(method -> {
    //             String visibility = method.getModifiers().contains("public") ? "+" : "-";
    //             String returnType = method.getRawReturnType().getSimpleName();
    //             lines.add("  " + visibility + " " + method.getName() + "() : " + returnType);
    //         });
    
    //         lines.add("}");
    //         lines.add("@enduml");
    
    //         String fileName = "target/diagrams/service-classes/" + className.toLowerCase() + "-class.puml";
    //         Files.createDirectories(Paths.get("target/diagrams/service-classes"));
    //         Files.write(Paths.get(fileName), lines);
    //         diagramCount++;
    
    //         System.out.println("✅ " + className + " → " + fileName);
    //     }
    
    //     if (diagramCount == 0) {
    //         System.out.println("⚠️ No *Service classes found.");
    //     } else {
    //         System.out.println("🎉 Generated " + diagramCount + " class diagram(s) for service classes.");
    //     }
    // }
    

    @Test
void generateUnifiedClassDiagram_ForAllServices() throws IOException {
    System.out.println("📐 Generating unified class diagram for all *Service classes...");

    JavaClasses classes = new ClassFileImporter()
            .importPackages("net.genai.ecommerce");

    List<JavaClass> serviceClasses = classes.stream()
            .filter(c -> c.getSimpleName().endsWith("Service"))
            .toList();

    if (serviceClasses.isEmpty()) {
        System.out.println("⚠️ No service classes found.");
        return;
    }

    List<String> lines = new ArrayList<>();
    lines.add("@startuml");
    lines.add("title Unified Class Diagram: All *Service Classes");

    for (JavaClass clazz : serviceClasses) {
        String className = clazz.getSimpleName();
        lines.add("");
        lines.add("class " + className + " {");

        // Fields
        clazz.getFields().forEach(field -> {
            String visibility = field.getModifiers().contains("private") ? "-" : "+";
            String fieldType = field.getRawType().getSimpleName();
            lines.add("  " + visibility + " " + field.getName() + " : " + fieldType);
        });

        // Methods
        clazz.getMethods().forEach(method -> {
            String visibility = method.getModifiers().contains("public") ? "+" : "-";
            String returnType = method.getRawReturnType().getSimpleName();
            lines.add("  " + visibility + " " + method.getName() + "() : " + returnType);
        });

        lines.add("}");
    }

    lines.add("@enduml");

    String outputPath = "target/diagrams/all-services-class-diagram.puml";
    Files.createDirectories(Paths.get("target/diagrams"));
    Files.write(Paths.get(outputPath), lines);

    System.out.println("✅ Unified class diagram written to: " + outputPath);
}

    private String getColorForClass(String className) {
        if (className.endsWith("Repository")) return "#Wheat";
        if (className.endsWith("Controller")) return "#LightBlue";
        if (className.endsWith("Service")) return "#LightGreen";
        if (className.endsWith("Dto") || className.endsWith("Entity") || className.endsWith("Model")) return "#MistyRose";
        return "";
    }


}
