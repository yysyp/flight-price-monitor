window.slideDataMap.set(3, `
  <div class="w-[1440px] h-[810px] slide-bg flex flex-col relative overflow-hidden">
    <!-- Header -->
    <div class="h-[100px] flex items-center px-16 border-b-2 border-primary">
      <h1 class="text-[40px] font-bold font-title text-primary">市场规模持续快速增长</h1>
    </div>
    
    <!-- Content -->
    <div class="flex-1 px-16 py-8 flex gap-8">
      <!-- Left: Data Cards -->
      <div class="w-1/2 flex flex-col gap-6">
        <!-- 2022 -->
        <div class="bg-white rounded-lg shadow-md p-6 border-l-4 border-primary">
          <div class="flex justify-between items-center">
            <div>
              <p class="text-neutral text-lg font-body mb-2">2022年</p>
              <p class="text-[48px] font-bold font-title text-primary">588.5<span class="text-2xl ml-1">亿元</span></p>
            </div>
            <div class="text-right">
              <p class="text-neutral text-base font-body">市场基础</p>
            </div>
          </div>
        </div>
        
        <!-- 2023 -->
        <div class="bg-white rounded-lg shadow-md p-6 border-l-4 border-accent-1">
          <div class="flex justify-between items-center">
            <div>
              <p class="text-neutral text-lg font-body mb-2">2023年</p>
              <p class="text-[48px] font-bold font-title text-accent-1">772.6<span class="text-2xl ml-1">亿元</span></p>
            </div>
            <div class="text-right">
              <p class="text-accent-2 text-[28px] font-bold font-body">+31.3%</p>
              <p class="text-neutral text-base font-body">同比增长</p>
            </div>
          </div>
        </div>
        
        <!-- 2024 -->
        <div class="bg-white rounded-lg shadow-md p-6 border-l-4 border-accent-2">
          <div class="flex justify-between items-center">
            <div>
              <p class="text-neutral text-lg font-body mb-2">2024年(预计)</p>
              <p class="text-[48px] font-bold font-title text-accent-2">994.2<span class="text-2xl ml-1">亿元</span></p>
            </div>
            <div class="text-right">
              <p class="text-neutral text-base font-body">持续增长</p>
            </div>
          </div>
        </div>
      </div>
      
      <!-- Right: Additional Info -->
      <div class="w-1/2 flex flex-col gap-6">
        <!-- Industry Count -->
        <div class="bg-gradient-to-br from-primary to-accent-1 rounded-lg shadow-md p-6 text-white">
          <h3 class="text-xl font-semibold font-title mb-4">行业数量增长</h3>
          <div class="flex justify-between items-end">
            <div class="text-center">
              <p class="text-sm font-body opacity-90">2019年</p>
              <p class="text-[40px] font-bold font-title">6.92<span class="text-lg">万家</span></p>
            </div>
            <div class="text-3xl">→</div>
            <div class="text-center">
              <p class="text-sm font-body opacity-90">2023年</p>
              <p class="text-[40px] font-bold font-title">7.86<span class="text-lg">万家</span></p>
            </div>
          </div>
        </div>
        
        <!-- Growth Rate -->
        <div class="bg-white rounded-lg shadow-md p-6">
          <h3 class="text-xl font-semibold font-title text-neutral mb-4">长期增长趋势</h3>
          <div class="flex items-center gap-4">
            <div class="flex-1 bg-gray-100 rounded-full h-8">
              <div class="bg-gradient-to-r from-primary to-accent-1 h-8 rounded-full flex items-center justify-center text-white font-bold text-lg" style="width: 85%">
                8-10%
              </div>
            </div>
            <p class="text-neutral text-base font-body">年复合增长率</p>
          </div>
        </div>
        
        <!-- Support Data -->
        <div class="bg-white rounded-lg shadow-md p-6">
          <h3 class="text-xl font-semibold font-title text-neutral mb-4">2025年最新数据</h3>
          <div class="space-y-3">
            <div class="flex items-center gap-3">
              <div class="w-2 h-2 bg-primary rounded-full"></div>
              <p class="text-neutral text-base font-body">交易订单同比增长 <span class="text-accent-2 font-bold">49%</span></p>
            </div>
            <div class="flex items-center gap-3">
              <div class="w-2 h-2 bg-accent-1 rounded-full"></div>
              <p class="text-neutral text-base font-body">夜间消费规模增长 <span class="text-accent-2 font-bold">55%+</span></p>
            </div>
          </div>
        </div>
      </div>
    </div>
    
    <!-- Bottom Decorative Bar -->
    <div class="absolute bottom-0 left-0 w-full h-2 bg-gradient-to-r from-primary via-accent-1 to-accent-2"></div>
  </div>
`);
