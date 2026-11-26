/*
 * Copyright by Zoltán Cseresnyés, Ruman Gerst
 *
 * Research Group Applied Systems Biology - Head: Prof. Dr. Marc Thilo Figge
 * https://www.leibniz-hki.de/en/applied-systems-biology.html
 * HKI-Center for Systems Biology of Infection
 * Leibniz Institute for Natural Product Research and Infection Biology - Hans Knöll Institute (HKI)
 * Adolf-Reichwein-Straße 23, 07745 Jena, Germany
 *
 * The project code is licensed under MIT.
 * See the LICENSE file provided with the code for the full license.
 */

package org.hkijena.jipipe.plugins.biorendering;

import org.apache.commons.compress.utils.Sets;
import org.hkijena.jipipe.JIPipe;
import org.hkijena.jipipe.JIPipeDependency;
import org.hkijena.jipipe.JIPipeJavaPlugin;
import org.hkijena.jipipe.JIPipeMutableDependency;
import org.hkijena.jipipe.api.JIPipeProgressInfo;
import org.hkijena.jipipe.api.service.JIPipeService;
import org.hkijena.jipipe.plugins.JIPipePrepackagedDefaultJavaPlugin;
import org.hkijena.jipipe.plugins.core.CorePlugin;
import org.hkijena.jipipe.plugins.parameters.library.jipipe.PluginCategoriesEnumParameter;
import org.hkijena.jipipe.plugins.parameters.library.jipipe.PluginCategoriesEnumParameterList;
import org.hkijena.jipipe.plugins.parameters.library.markup.HTMLText;
import org.hkijena.jipipe.plugins.parameters.library.primitives.list.StringList;
import org.hkijena.jipipe.utils.JIPipeResourceManager;
import org.scijava.Context;
import org.scijava.plugin.Plugin;

import java.util.Set;

@Plugin(type = JIPipeJavaPlugin.class)
public class BioRenderingPlugin extends JIPipePrepackagedDefaultJavaPlugin {

    /**
     * Dependency instance to be used for creating the set of dependencies
     */
    public static final JIPipeDependency AS_DEPENDENCY = new JIPipeMutableDependency("org.hkijena.jipipe:3d-bio-rendering",
            JIPipe.getJIPipeVersion(),
            "3D Bio Rendering support");

    public static final JIPipeResourceManager RESOURCES = new JIPipeResourceManager(BioRenderingPlugin.class, "org/hkijena/jipipe/plugins/biorendering");

    public BioRenderingPlugin() {
    }

    @Override
    public PluginCategoriesEnumParameterList getCategories() {
        return new PluginCategoriesEnumParameterList(PluginCategoriesEnumParameter.CATEGORY_3D);
    }

    @Override
    public Set<JIPipeDependency> getDependencies() {
        return Sets.newHashSet(CorePlugin.AS_DEPENDENCY);
    }

    @Override
    public StringList getDependencyCitations() {
        return new StringList();
    }

    @Override
    public String getName() {
        return "3D Bio Rendering";
    }

    @Override
    public boolean isBeta() {
        return true;
    }

    @Override
    public StringList getDependencyProvides() {
        return new StringList();
    }

    @Override
    public HTMLText getDescription() {
        return new HTMLText("3D Bio-Rendering based on the example of IMARIS.");
    }

    @Override
    public void register(JIPipeService jiPipe, Context context, JIPipeProgressInfo progressInfo) {
        // Register datatypes and nodes here
    }

    @Override
    public String getDependencyId() {
        return "org.hkijena.jipipe:3d-bio-rendering";
    }
}