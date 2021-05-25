/*
 * Copyright (C) 2019 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.example.viewbinding;

import android.content.Context;
import android.support.test.InstrumentationRegistry;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.example.viewbinding.databinding.IncludeMergeLayoutBinding;
import com.example.viewbinding.databinding.MergeWithIncludeBinding;
import com.example.viewbinding.databinding.SimpleBinding;
import org.junit.Test;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertSame;

public final class IncludeMergeLayoutTest {
    private final Context context = InstrumentationRegistry.getTargetContext();
    private final LayoutInflater inflater = LayoutInflater.from(context);

    @Test public void works() {
        ViewGroup parent = new LinearLayout(context);
        IncludeMergeLayoutBinding binding = IncludeMergeLayoutBinding.inflate(
                inflater,
                parent,
                true
        );

        assertNotNull(binding.includedMergeLayout);
        // merge gets parent as root
        assertSame(binding.includedMergeLayout.getRoot(), binding.getRoot());
        assertNotNull(binding.includedMergeLayout.one);
        assertNotNull(binding.includedMergeLayout.two);

        assertSame(binding.includedMergeLayoutFromLib.getRoot(), binding.getRoot());
        assertNotNull(binding.includedMergeLayoutFromLib.libOne);
        assertNotNull(binding.includedMergeLayoutFromLib.libTwo);
    }
}
