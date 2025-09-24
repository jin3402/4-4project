package com.cookandriod.checkboxexample2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.*

class MainActivity : AppCompatActivity() {

    // 위젯 변수 선언
    private lateinit var switchStart: Switch
    private lateinit var tvQuestion: TextView
    private lateinit var rgVersions: RadioGroup
    private lateinit var rbOreo: RadioButton
    private lateinit var rbPie: RadioButton
    private lateinit var rbQ: RadioButton
    private lateinit var ivImage: ImageView
    private lateinit var llButtons: LinearLayout
    private lateinit var btnExit: Button
    private lateinit var btnReset: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        title = "4-4과제"


        switchStart = findViewById(R.id.switch_start)
        tvQuestion = findViewById(R.id.tv_question)
        rgVersions = findViewById(R.id.rg_versions)
        rbOreo = findViewById(R.id.rb_oreo)
        rbPie = findViewById(R.id.rb_pie)
        rbQ = findViewById(R.id.rb_q10)
        ivImage = findViewById(R.id.iv_image)
        llButtons = findViewById(R.id.ll_buttons)
        btnExit = findViewById(R.id.btn_exit)
        btnReset = findViewById(R.id.btn_reset)

        // 1. '시작함' 스위치
        switchStart.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                // 스위치가 켜지면 나머지 위젯들을 화면에 보이게 함
                tvQuestion.visibility = View.VISIBLE
                rgVersions.visibility = View.VISIBLE
                ivImage.visibility = View.VISIBLE
                llButtons.visibility = View.VISIBLE
            } else {
                // 스위치가 꺼지면 리셋
                resetToInitialState()
            }
        }

        // 2. 라디오 그룹 리스너
        rgVersions.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.rb_oreo -> ivImage.setImageResource(R.drawable.oreo)
                R.id.rb_pie -> ivImage.setImageResource(R.drawable.pie)
                R.id.rb_q10 -> ivImage.setImageResource(R.drawable.q10)
            }
        }

        // 3. '종료' 버튼
        btnExit.setOnClickListener {
            finish() //
        }

        // 4. '처음으로' 버튼
        btnReset.setOnClickListener {
            resetToInitialState()
        }
    }

    // 초기 상태
    private fun resetToInitialState() {
        // 스위치 끄기
        switchStart.isChecked = false

        // 라디오 버튼 선택 해제
        rgVersions.clearCheck()
        // 이미지 숨기기
        ivImage.setImageDrawable(null)

        // 숨김 처리
        tvQuestion.visibility = View.INVISIBLE
        rgVersions.visibility = View.INVISIBLE
        ivImage.visibility = View.INVISIBLE
        llButtons.visibility = View.INVISIBLE
    }
}
