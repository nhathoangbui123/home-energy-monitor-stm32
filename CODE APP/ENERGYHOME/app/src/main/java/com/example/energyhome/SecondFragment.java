package com.example.energyhome;

import android.os.Bundle;
import android.provider.ContactsContract;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class SecondFragment extends Fragment {
    DatabaseReference DATA;
    @Override
    public View onCreateView(
            LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState

    ) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_second, container, false);
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        //PAGE ENERGY TO PAGE CONTROL
        view.findViewById(R.id.button_second).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                NavHostFragment.findNavController(SecondFragment.this)
                        .navigate(R.id.action_SecondFragment_to_FirstFragment);
            }
        });
        //BUTTON DEVICE 1 ON
        view.findViewById(R.id.btn1on).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Snackbar.make(v, "DEVICE 1 ON", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();
                DATA = FirebaseDatabase.getInstance().getReference();
                DATA.child("CONTROL").child("DEVICE1").setValue("1");
            }
        });
        //BUTTON DEVICE 1 OFF
        view.findViewById(R.id.btn1off).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Snackbar.make(v, "DEVICE 1 OFF", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();
                DATA = FirebaseDatabase.getInstance().getReference();
                DATA.child("CONTROL").child("DEVICE1").setValue("0");
            }
        });
        //BUTTON DEVICE 2 ON
        view.findViewById(R.id.btn2on).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Snackbar.make(v, "DEVICE 2 ON", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();
                DATA = FirebaseDatabase.getInstance().getReference();
                DATA.child("CONTROL").child("DEVICE2").setValue("1");
            }
        });
        //BUTTON DEVICE 2 OFF
        view.findViewById(R.id.btn2off).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Snackbar.make(v, "DEVICE 2 OFF", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();
                DATA = FirebaseDatabase.getInstance().getReference();
                DATA.child("CONTROL").child("DEVICE2").setValue("0");
            }
        });
        //BUTTON DEVICE 3 ON
        view.findViewById(R.id.btn3on).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Snackbar.make(v, "DEVICE 3 ON", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();
                DATA = FirebaseDatabase.getInstance().getReference();
                DATA.child("CONTROL").child("DEVICE3").setValue("1");
            }
        });
        //BUTTON DEVICE 3 OFF
        view.findViewById(R.id.btn3off).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Snackbar.make(v, "DEVICE 3 OFF", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();
                DATA = FirebaseDatabase.getInstance().getReference();
                DATA.child("CONTROL").child("DEVICE3").setValue("0");
            }
        });
        //BUTTON ALL DEVICE ON
        view.findViewById(R.id.btnallon).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Snackbar.make(v, "ALL DEVICE ON", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();
                DATA = FirebaseDatabase.getInstance().getReference();
                DATA.child("CONTROL").child("ALL DEVICE").setValue("1", new DatabaseReference.CompletionListener() {
                    @Override
                    public void onComplete(@Nullable DatabaseError error, @NonNull DatabaseReference ref) {
                        if (error == null) {
                            Snackbar.make(v, "TẤT CẢ THIẾT BỊ ĐÃ ĐƯỢC BẬT", Snackbar.LENGTH_LONG)
                                    .setAction("Action", null).show();
                        }
                        else {
                            Snackbar.make(v, "TẤT CẢ THIẾT BỊ CHƯA ĐƯỢC BẬT", Snackbar.LENGTH_LONG)
                                    .setAction("Action", null).show();
                        }
                    }
                });
            }
        });
        //BUTTON ALL DEVICE OFF
        view.findViewById(R.id.btnalloff).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Snackbar.make(v, "ALL DEVICE OFF", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();
                DATA = FirebaseDatabase.getInstance().getReference();
                DATA.child("CONTROL").child("ALL DEVICE").setValue("0", new DatabaseReference.CompletionListener() {
                    @Override
                    public void onComplete(@Nullable DatabaseError error, @NonNull DatabaseReference ref) {
                        if (error == null) {
                            Snackbar.make(v, "TẤT CẢ THIẾT BỊ ĐÃ ĐƯỢC TẮT", Snackbar.LENGTH_LONG)
                                    .setAction("Action", null).show();
                        }
                        else {
                            Snackbar.make(v, "TẤT CẢ THIẾT BỊ CHƯA ĐƯỢC TẮT", Snackbar.LENGTH_LONG)
                                    .setAction("Action", null).show();
                        }
                    }
                });
            }
        });
    }
}