#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
背单词166天纪念奖章生成器
创建专业级的奖章设计
"""

from PIL import Image, ImageDraw, ImageFont, ImageFilter, ImageEnhance
import math

def create_medal():
    """创建背单词166天纪念奖章"""
    
    # 创建高分辨率画布
    width = 800
    height = 1000
    img = Image.new('RGB', (width, height), '#1a1a2e')
    draw = ImageDraw.Draw(img)
    
    # 中心点
    center_x = width // 2
    center_y = height // 2 - 50
    
    # 外圈光晕效果
    for i in range(50, 0, -2):
        alpha = int(255 * (1 - i/50) * 0.3)
        radius = 320 + i
        halo_img = Image.new('RGBA', (width, height), (0, 0, 0, 0))
        halo_draw = ImageDraw.Draw(halo_img)
        halo_draw.ellipse([
            center_x - radius, center_y - radius,
            center_x + radius, center_y + radius
        ], fill=(255, 215, 0, alpha))
        img.paste(Image.alpha_composite(halo_img, img.convert('RGBA')), (0, 0))
    
    # 主奖章外圈
    outer_radius = 280
    for i in range(20, 0, -1):
        shade = 40 - i * 2
        color = (
            min(255, 200 + shade),
            min(255, 170 + shade),
            min(255, 50 + shade)
        )
        draw.ellipse([
            center_x - outer_radius + i, center_y - outer_radius + i,
            center_x + outer_radius - i, center_y + outer_radius - i
        ], outline=color, width=2)
    
    # 主奖章本体
    main_radius = 250
    # 金色渐变背景
    for r in range(main_radius, 0, -1):
        ratio = r / main_radius
        brightness = 255 * (1 - ratio * 0.4)
        color = (
            int(218 * ratio),
            int(165 * ratio),
            int(32 * ratio)
        )
        draw.ellipse([
            center_x - r, center_y - r,
            center_x + r, center_y + r
        ], fill=color)
    
    # 内圈装饰
    inner_radius = 220
    for i in range(15, 0, -1):
        alpha = int(255 * (i/15) * 0.4)
        overlay = Image.new('RGBA', (width, height), (0, 0, 0, 0))
        overlay_draw = ImageDraw.Draw(overlay)
        overlay_draw.ellipse([
            center_x - inner_radius - i, center_y - inner_radius - i,
            center_x + inner_radius + i, center_y + inner_radius + i
        ], fill=(255, 223, 0, alpha))
        img.paste(Image.alpha_composite(overlay, img.convert('RGBA')), (0, 0))
    
    # 166 天大数字
    try:
        font_large = ImageFont.truetype(
            "C:\\Windows\\Fonts\\Arial\\Arial\\Arial Black.TTF", 
            160
        )
    except:
        font_large = ImageFont.load_default()
    
    text = "166"
    bbox = draw.textbbox((0, 0), text, font=font_large)
    text_width = bbox[2] - bbox[0]
    text_height = bbox[3] - bbox[1]
    
    # 绘制文字阴影
    shadow_offset = 3
    for i in range(3):
        alpha = int(50 * (3-i) / 3)
        shadow_color = (0, 0, 0, alpha)
        shadow_img = Image.new('RGBA', (width, height), (0, 0, 0, 0))
        shadow_draw = ImageDraw.Draw(shadow_img)
        shadow_draw.text((
            center_x - text_width // 2 + shadow_offset - i,
            center_y - text_height // 2 + shadow_offset - i
        ), text, font=font_large, fill=shadow_color)
        img.paste(Image.alpha_composite(shadow_img, img.convert('RGBA')), (0, 0))
    
    # 绘制主文字
    draw.text((
        center_x - text_width // 2,
        center_y - text_height // 2
    ), text, font=font_large, fill='#1a1a2e')
    
    # "天" 字
    try:
        font_small = ImageFont.truetype(
            "C:\\Windows\\Fonts\\Arial\\Arial\\Arial.TTF", 
            36
        )
    except:
        font_small = ImageFont.load_default()
    
    days_text = "天"
    days_bbox = draw.textbbox((0, 0), days_text, font=font_small)
    days_width = days_bbox[2] - days_bbox[0]
    days_height = days_bbox[3] - days_bbox[1]
    
    draw.text((
        center_x - days_width // 2,
        center_y + text_height // 2 - 20
    ), days_text, font=font_small, fill='#1a1a2e')
    
    # "背单词成就" 标题
    try:
        font_title = ImageFont.truetype(
            "C:\\Windows\\Fonts\\Arial\\Arial\\Arial.TTF", 
            28
        )
    except:
        font_title = ImageFont.load_default()
    
    title = "背单词成就"
    title_bbox = draw.textbbox((0, 0), title, font=font_title)
    title_width = title_bbox[2] - title_bbox[0]
    
    draw.text((
        center_x - title_width // 2,
        center_y - main_radius - 80
    ), title, font=font_title, fill='#ffd700')
    
    # 底部日期
    try:
        font_date = ImageFont.truetype(
            "C:\\Windows\\Fonts\\Arial\\Arial\\Arial.TTF", 
            20
        )
    except:
        font_date = ImageFont.load_default()
    
    from datetime import datetime
    date_str = datetime.now().strftime("%Y.%m.%d")
    date_bbox = draw.textbbox((0, 0), date_str, font=font_date)
    date_width = date_bbox[2] - date_bbox[0]
    
    draw.text((
        center_x - date_width // 2,
        center_y + main_radius + 60
    ), date_str, font=font_date, fill='#ffd700')
    
    # 装饰性星星
    star_color = '#ffd700'
    for angle in range(0, 360, 45):
        rad = math.radians(angle)
        star_x = center_x + math.cos(rad) * (main_radius + 40)
        star_y = center_y + math.sin(rad) * (main_radius + 40)
        
        # 绘制星星
        star_size = 12
        points = []
        for i in range(10):
            r = star_size if i % 2 == 0 else star_size // 2
            star_angle = math.radians(angle + i * 36 - 90)
            points.append((
                star_x + r * math.cos(star_angle),
                star_y + r * math.sin(star_angle)
            ))
        
        draw.polygon(points, fill=star_color)
    
    # 顶部丝带效果
    ribbon_top_y = center_y - main_radius - 50
    ribbon_points = [
        (center_x - 120, ribbon_top_y),
        (center_x - 100, ribbon_top_y - 40),
        (center_x - 60, ribbon_top_y - 80),
        (center_x, ribbon_top_y - 100),
        (center_x + 60, ribbon_top_y - 80),
        (center_x + 100, ribbon_top_y - 40),
        (center_x + 120, ribbon_top_y)
    ]
    
    ribbon_color = '#c41e3a'
    draw.polygon(ribbon_points, fill=ribbon_color)
    
    # 底部标语
    try:
        font_slogan = ImageFont.truetype(
            "C:\\Windows\\Fonts\\Arial\\Arial\\Arial.TTF", 
            24
        )
    except:
        font_slogan = ImageFont.load_default()
    
    slogan = "坚持·成就·未来"
    slogan_bbox = draw.textbbox((0, 0), slogan, font=font_slogan)
    slogan_width = slogan_bbox[2] - slogan_bbox[0]
    
    draw.text((
        center_x - slogan_width // 2,
        height - 100
    ), slogan, font=font_slogan, fill='#ffd700')
    
    # 添加细腻的光泽效果
    img = img.filter(ImageFilter.SMOOTH)
    
    # 保存图片
    output_path = "medal_166_days.png"
    img.save(output_path, 'PNG', quality=100, optimize=True)
    print(f"Medal created: {output_path}")
    
    return img

if __name__ == '__main__':
    create_medal()
