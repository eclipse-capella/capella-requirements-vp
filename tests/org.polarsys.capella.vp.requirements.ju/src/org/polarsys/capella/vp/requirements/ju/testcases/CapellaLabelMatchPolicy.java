/*******************************************************************************
 * Copyright (c) 2026 THALES GLOBAL SERVICES.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0
 *
 * SPDX-License-Identifier: EPL-2.0
 *
 * Contributors:
 *    Thales - initial API and implementation
 *******************************************************************************/
package org.polarsys.capella.vp.requirements.ju.testcases;

import org.eclipse.emf.common.notify.AdapterFactory;
import org.eclipse.emf.diffmerge.generic.api.scopes.ITreeDataScope;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.edit.provider.IItemLabelProvider;
import org.polarsys.capella.core.compare.CapellaMatchPolicy;
import org.polarsys.capella.core.model.handler.provider.CapellaAdapterFactoryProvider;

/**
 * Uses Capella's decorated labels when comparing imported ReqIF models with their reference fixtures.
 */
final class CapellaLabelMatchPolicy extends CapellaMatchPolicy {

  @Override
  protected String getLabel(EObject element, ITreeDataScope<EObject> scope) {
    // The generic EMF registry can select generated providers whose labels contain random model IDs.
    AdapterFactory factory = CapellaAdapterFactoryProvider.getInstance().getAdapterFactory();
    Object adapter = factory.adapt(element, IItemLabelProvider.class);
    return adapter instanceof IItemLabelProvider provider ? provider.getText(element) : null;
  }
}
