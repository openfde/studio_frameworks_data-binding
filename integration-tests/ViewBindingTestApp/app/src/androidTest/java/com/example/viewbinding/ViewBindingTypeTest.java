package com.example.viewbinding;

import static org.junit.Assert.assertEquals;

import android.content.Context;
import android.content.res.Configuration;
import android.support.test.InstrumentationRegistry;
import android.support.test.runner.AndroidJUnit4;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.viewbinding.databinding.ViewBindingTypeLayoutBinding;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class ViewBindingTypeTest {
    private final Context context = InstrumentationRegistry.getTargetContext();

    @Test
    public void bindPortrait() {
        LayoutInflater inflater = LayoutInflater.from(context);
        ViewBindingTypeLayoutBinding.inflate(
            inflater,
            null,
            false
        );
    }

    @Test
    public void bindLandscape() {
        Configuration newConfig = new Configuration(context.getResources().getConfiguration());
        newConfig.orientation = Configuration.ORIENTATION_LANDSCAPE;
        Context landscapeContext = context.createConfigurationContext(newConfig);
        LayoutInflater inflater = LayoutInflater.from(landscapeContext);
        ViewBindingTypeLayoutBinding.inflate(
                inflater,
                null,
                false
        );
    }

    @Test
    public void checkTypes() {
        Map<String, Class<?>> fieldTypes = new HashMap<>();
        for(Field field : ViewBindingTypeLayoutBinding.class.getDeclaredFields()) {
            fieldTypes.put(field.getName(), field.getType());
        }
        assertEquals(
                TextView.class,
                fieldTypes.get("typeMatchesOtherLayout")
        );
        assertEquals(
                ViewGroup.class,
                fieldTypes.get("onlyInLandscape")
        );
        assertEquals(
                ViewGroup.class,
                fieldTypes.get("onlyInPortrait")
        );
        assertEquals(
                ImageView.class,
                fieldTypes.get("imageButtonAsImageView")
        );
    }
}
