package net.metaquotes.common.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import defpackage.vb2;
import net.metaquotes.common.ui.TextInput;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class TextInput extends FrameLayout {
    private EditText m;
    private TextView n;
    private int o;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (TextInput.this.m != null) {
                TextInput.this.m.requestFocus();
                InputMethodManager inputMethodManager = (InputMethodManager) TextInput.this.n.getContext().getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(TextInput.this.m, 0);
                }
            }
            return false;
        }
    }

    public TextInput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = null;
        this.n = null;
        this.o = 0;
        setupUi(context);
        e(context, attributeSet);
    }

    private void e(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, vb2.m2, 0, 0);
        try {
            String string = obtainStyledAttributes.getString(0);
            String string2 = obtainStyledAttributes.getString(1);
            int integer = obtainStyledAttributes.getInteger(2, 0);
            this.n.setText(string);
            this.m.setHint(string2);
            setInputType(integer);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(CharSequence charSequence) {
        this.m.beginBatchEdit();
        this.m.setText(charSequence);
        if (charSequence != null) {
            EditText editText = this.m;
            editText.setSelection(editText.getText().length());
        }
        this.m.endBatchEdit();
    }

    private void setupUi(Context context) {
        View.inflate(context, R.layout.record_text_input, this);
        this.m = (EditText) findViewById(R.id.value);
        TextView textView = (TextView) findViewById(R.id.hint);
        this.n = textView;
        if (textView != null) {
            textView.setOnTouchListener(new a());
        }
    }

    public void d(TextWatcher textWatcher) {
        this.m.addTextChangedListener(textWatcher);
    }

    public CharSequence getText() {
        EditText editText = this.m;
        return editText != null ? editText.getText() : "";
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        EditText editText = this.m;
        if (editText != null) {
            if (z) {
                editText.setEnabled(true);
                this.m.setInputType(this.o);
            } else {
                editText.setInputType(0);
                this.m.setEnabled(false);
            }
        }
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        EditText editText = this.m;
        if (editText != null) {
            editText.setFilters(inputFilterArr);
        }
    }

    public void setInputType(int i) {
        this.o = i;
        EditText editText = this.m;
        if (editText != null) {
            editText.setInputType(i);
        }
    }

    public void setLeftHint(CharSequence charSequence) {
        TextView textView = this.n;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setRightHint(CharSequence charSequence) {
        this.m.setHint(charSequence);
    }

    public void setText(final CharSequence charSequence) {
        EditText editText;
        Editable text = this.m.getText();
        if ((text == null || charSequence == null || !text.toString().contentEquals(charSequence)) && (editText = this.m) != null) {
            editText.post(new Runnable() { // from class: e03
                @Override // java.lang.Runnable
                public final void run() {
                    TextInput.this.f(charSequence);
                }
            });
        }
    }

    public TextInput(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = null;
        this.n = null;
        this.o = 0;
        setupUi(context);
        e(context, attributeSet);
    }
}
