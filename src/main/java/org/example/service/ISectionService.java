import org.example.model.Department;
import org.example.model.Section;

public void addSectionToDepartment(Section newSection, Department dept) {
    // Phase 4: Duplicate Section Validation
    for (Section existingSection : dept.getSections()) {
        if (existingSection.getSectionID() == newSection.getSectionID()) {
            System.out.println("CRITICAL ERROR: Section ID " + newSection.getSectionID() + " already exists in " + dept.getDepartmentName());
            return; // EXIT immediately so the duplicate is not added
        }
        if (existingSection.getSectionName().equalsIgnoreCase(newSection.getSectionName())) {
            System.out.println("CRITICAL ERROR: Section Name '" + newSection.getSectionName() + "' is already taken.");
            return; // EXIT immediately
        }
    }

    // Only adds if the loop finishes without finding a duplicate
    dept.getSections().add(newSection);
    System.out.println("SUCCESS: Section " + newSection.getSectionName() + " created.");
}

void main() {
}