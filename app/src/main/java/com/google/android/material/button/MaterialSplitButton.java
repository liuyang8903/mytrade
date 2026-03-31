package com.google.android.material.button;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialSplitButton;
import defpackage.ej1;
import defpackage.gb2;
import defpackage.lb2;
import defpackage.m92;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MaterialSplitButton extends MaterialButtonGroup {
    private static final int x = lb2.x;

    public MaterialSplitButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.R);
    }

    @Override // com.google.android.material.button.MaterialButtonGroup, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            throw new IllegalArgumentException("MaterialSplitButton can only hold MaterialButtons.");
        }
        if (getChildCount() > 2) {
            throw new IllegalArgumentException("MaterialSplitButton can only hold two MaterialButtons.");
        }
        MaterialButton materialButton = (MaterialButton) view;
        super.addView(view, i, layoutParams);
        if (indexOfChild(view) == 1) {
            materialButton.setCheckable(true);
            materialButton.setA11yClassName(Button.class.getName());
            if (Build.VERSION.SDK_INT >= 30) {
                materialButton.setStateDescription(getResources().getString(materialButton.isChecked() ? gb2.q : gb2.p));
                materialButton.e(new MaterialButton.b() { // from class: dj1
                    @Override // com.google.android.material.button.MaterialButton.b
                    public final void a(MaterialButton materialButton2, boolean z) {
                        materialButton2.setStateDescription(MaterialSplitButton.this.getResources().getString(r2 ? gb2.q : gb2.p));
                    }
                });
            }
        }
    }

    public MaterialSplitButton(Context context, AttributeSet attributeSet, int i) {
        super(ej1.d(context, attributeSet, i, x), attributeSet, i);
    }
}
