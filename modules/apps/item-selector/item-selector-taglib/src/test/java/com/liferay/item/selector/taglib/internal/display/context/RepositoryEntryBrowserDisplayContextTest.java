/**
 * SPDX-FileCopyrightText: (c) 2000 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.liferay.item.selector.taglib.internal.display.context;

import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.test.util.RandomTestUtil;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.test.rule.LiferayUnitTestRule;

import jakarta.servlet.http.HttpServletRequest;

import org.junit.Assert;
import org.junit.ClassRule;
import org.junit.Rule;
import org.junit.Test;

import org.mockito.MockedStatic;
import org.mockito.Mockito;

/**
 * @author Saurasish Basak
 */
public class RepositoryEntryBrowserDisplayContextTest {

	@ClassRule
	@Rule
	public static final LiferayUnitTestRule liferayUnitTestRule =
		LiferayUnitTestRule.INSTANCE;

	@Test
	public void testGetGroupLabel() throws Exception {
		Group group = Mockito.mock(Group.class);

		Mockito.when(
			group.isCompany()
		).thenReturn(
			true
		);

		String descriptiveName = RandomTestUtil.randomString();

		Mockito.when(
			group.getDescriptiveName(LocaleUtil.getDefault())
		).thenReturn(
			descriptiveName
		);

		try (MockedStatic<GroupLocalServiceUtil>
				groupLocalServiceUtilMockedStatic = Mockito.mockStatic(
					GroupLocalServiceUtil.class);
			MockedStatic<HtmlUtil> htmlUtilMockedStatic = Mockito.mockStatic(
				HtmlUtil.class)) {

			groupLocalServiceUtilMockedStatic.when(
				() -> GroupLocalServiceUtil.getGroup(Mockito.anyLong())
			).thenReturn(
				group
			);

			String escapedDescriptiveName = RandomTestUtil.randomString();

			htmlUtilMockedStatic.when(
				() -> HtmlUtil.escape(descriptiveName)
			).thenReturn(
				escapedDescriptiveName
			);

			RepositoryEntryBrowserDisplayContext
				repositoryEntryBrowserDisplayContext =
					new RepositoryEntryBrowserDisplayContext(
						Mockito.mock(HttpServletRequest.class));

			Assert.assertEquals(
				escapedDescriptiveName,
				repositoryEntryBrowserDisplayContext.getGroupLabel(
					RandomTestUtil.randomLong(), LocaleUtil.getDefault()));
		}
	}

}