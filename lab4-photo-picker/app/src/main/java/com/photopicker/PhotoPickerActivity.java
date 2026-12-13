package com.photopicker;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.button.MaterialButton;

// 实验一：系统照片选择器，选择后在本页预览
public class PhotoPickerActivity extends AppCompatActivity {

    private static final String STATE_URI = "selected_uri";

    private ImageView imagePreview;
    private View emptyView;
    private MaterialButton pickButton;
    private Uri selectedUri;

    // 照片选择器返回结果：选中图片时拿到 content:// URI
    private final ActivityResultLauncher<PickVisualMediaRequest> pickImage =
            registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
                if (uri != null) {
                    selectedUri = uri;
                    showImage();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        imagePreview = findViewById(R.id.image_preview);
        emptyView = findViewById(R.id.empty_view);
        pickButton = findViewById(R.id.btn_pick);

        if (savedInstanceState != null) {
            String saved = savedInstanceState.getString(STATE_URI);
            if (saved != null) {
                selectedUri = Uri.parse(saved);
                showImage();
            }
        }

        pickButton.setOnClickListener(v -> pickImage.launch(
                new PickVisualMediaRequest.Builder()
                        .setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE)
                        .build()));
    }

    // 显示选中的图片，并切换空态与按钮文字
    private void showImage() {
        imagePreview.setImageURI(null);
        imagePreview.setImageURI(selectedUri);
        imagePreview.setVisibility(View.VISIBLE);
        emptyView.setVisibility(View.GONE);
        pickButton.setText(R.string.reselect_image);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        if (selectedUri != null) {
            outState.putString(STATE_URI, selectedUri.toString());
        }
    }
}
