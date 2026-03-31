package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class mz extends FrameLayout {
    private ImageView m;
    private TextView n;
    private final e2 o;

    public mz(Context context, e2 e2Var) {
        super(context);
        this.o = e2Var;
        setupUi(context);
    }

    private void setupUi(Context context) {
        View.inflate(context, za2.U, this);
        this.m = (ImageView) findViewById(ma2.y1);
        this.n = (TextView) findViewById(ma2.g4);
        if (this.m != null && !isInEditMode()) {
            this.m.setImageDrawable(en.a(context, this.o, null));
        }
        setClickable(true);
    }

    public void setUser(ChatUser chatUser) {
        if (chatUser == null) {
            return;
        }
        setTag(chatUser);
        Context context = getContext();
        ImageView imageView = this.m;
        if (imageView != null) {
            imageView.setImageDrawable(en.b(context, this.o, chatUser));
        }
        TextView textView = this.n;
        if (textView != null) {
            textView.setText(lz.b(chatUser));
        }
    }
}
